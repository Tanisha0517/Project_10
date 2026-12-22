
package com.rays.common;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.jasperreports.export.SimpleDocxReportConfiguration;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;

public abstract class BaseReportCtl<
        F extends BaseForm,
        T extends BaseDTO,
        S extends BaseServiceInt<T>> {

    private static final Logger log =
            LoggerFactory.getLogger(BaseReportCtl.class);

    public static final String PDF = "pdf";
    public static final String DOC = "doc";

    private static final Map<String, JasperReport> REPORT_CACHE =
            new ConcurrentHashMap<>();

    /**
     * Returns JRXML template path based on DTO name.
     */
    protected String getReportView(T dto) {

        String dtoName = dto.getClass().getSimpleName();

        if (dtoName.endsWith("DTO")) {
            dtoName = dtoName.substring(0, dtoName.length() - 3);
        }

        return "/reports/" + dtoName + "ListReport.jrxml";
    }

    /**
     * Compiles and caches JRXML report.
     */
    private JasperReport getCompiledReport(String path)
            throws Exception {

        JasperReport report = REPORT_CACHE.get(path);

        if (report != null) {
            return report;
        }

        synchronized (REPORT_CACHE) {

            report = REPORT_CACHE.get(path);

            if (report == null) {

                try (InputStream input =
                        getClass().getResourceAsStream(path)) {

                    if (input == null) {
                        throw new IllegalStateException(
                                "Report template not found: " + path);
                    }

                    report = JasperCompileManager.compileReport(input);

                    REPORT_CACHE.put(path, report);
                }
            }
        }

        return report;
    }

    /**
     * Generates PDF or DOCX report.
     */
    protected void generateReport(
            F form,
            S baseService,
            UserContext userContext,
            String type,
            HttpServletResponse response) {

        try {

            // Validate report type
            if (type == null ||
                    (!PDF.equalsIgnoreCase(type)
                    && !DOC.equalsIgnoreCase(type))) {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid report type");
                return;
            }

            // Get DTO from form
            T dto = (T) form.getDto();

            if (dto == null) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid report data");
                return;
            }

            // Fetch all matching records
            List<T> list = baseService.search(dto, userContext);

            // Get report template
            String reportPath = getReportView(dto);

            // Compile report
            JasperReport jasperReport =
                    getCompiledReport(reportPath);

            // Create datasource
            JRBeanCollectionDataSource dataSource =
                    new JRBeanCollectionDataSource(list);

            // Fill report
            JasperPrint jasperPrint =
                    JasperFillManager.fillReport(
                            jasperReport,
                            new HashMap<String, Object>(),
                            dataSource);

            // DOCX export
            if (DOC.equalsIgnoreCase(type)) {

                response.setContentType(
                    "application/vnd.openxmlformats-officedocument.wordprocessingml.document");

                response.setHeader(
                        "Content-Disposition",
                        "attachment; filename=Report.docx");

                JRDocxExporter exporter = new JRDocxExporter();

                exporter.setExporterInput(
                        new SimpleExporterInput(jasperPrint));

                exporter.setExporterOutput(
                        new SimpleOutputStreamExporterOutput(
                                response.getOutputStream()));

                exporter.setConfiguration(
                        new SimpleDocxReportConfiguration());

                exporter.exportReport();

            } else {

                // PDF export
                response.setContentType("application/pdf");

                response.setHeader(
                        "Content-Disposition",
                       
                        "inline; filename=UserReport.pdf");

                JasperExportManager.exportReportToPdfStream(
                        jasperPrint,
                        response.getOutputStream());
            }

        } catch (Exception e) {

            log.error("Report generation failed", e);

            try {
                if (!response.isCommitted()) {
                    response.sendError(
                            HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                            "Failed to generate report");
                }
            } catch (IOException ignored) {
                log.error("Unable to send report error response", ignored);
            }
        }
    }
}
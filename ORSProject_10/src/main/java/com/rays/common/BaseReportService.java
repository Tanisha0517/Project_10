
package com.rays.common;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Component;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Component
public class BaseReportService {

    public byte[] generateReport(List<?> list, String reportPath)
            throws Exception {

        InputStream inputStream =
                getClass().getResourceAsStream(reportPath);

        if (inputStream == null) {
            throw new IllegalStateException(
                    "Report file not found: " + reportPath);
        }

        try (InputStream stream = inputStream) {

            JasperReport report =
                    JasperCompileManager.compileReport(stream);

            JRBeanCollectionDataSource dataSource =
                    new JRBeanCollectionDataSource(list);

            JasperPrint print =
                    JasperFillManager.fillReport(
                            report,
                            new HashMap<String, Object>(),
                            dataSource);

            return JasperExportManager.exportReportToPdf(print);
        }
    }
}

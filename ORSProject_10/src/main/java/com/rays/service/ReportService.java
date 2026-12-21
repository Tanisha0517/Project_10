
package com.rays.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Service;

import com.rays.dto.RoleDTO;
import com.rays.dto.UserDTO;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Service
public class ReportService {

    public byte[] generateUserReport(List<UserDTO> userList)
            throws JRException, IOException {

        // 1. Load JRXML file
        InputStream inputStream = getClass()
                .getResourceAsStream("/reports/user_report.jrxml");

        if (inputStream == null) {
            throw new IllegalStateException(
                    "User report JRXML file not found");
        }

        try (InputStream stream = inputStream) {

            // 2. Compile JRXML
            JasperReport jasperReport =
                    JasperCompileManager.compileReport(stream);

            // 3. Convert UserDTO list into data source
            JRBeanCollectionDataSource dataSource =
                    new JRBeanCollectionDataSource(userList);

            // 4. Fill report with data
            JasperPrint jasperPrint =
                    JasperFillManager.fillReport(
                            jasperReport,
                            new HashMap<String, Object>(),
                            dataSource
                    );

            // 5. Export report into PDF
            return JasperExportManager.exportReportToPdf(jasperPrint);
        }
    }
    
    
    // Role Report
    public byte[] generateRoleReport(List<RoleDTO> roleList)
            throws JRException, IOException {

        InputStream inputStream = getClass()
                .getResourceAsStream("/reports/role_report.jrxml");

        if (inputStream == null) {
            throw new IllegalStateException(
                    "Role report JRXML file not found");
        }

        try (InputStream stream = inputStream) {

            JasperReport jasperReport =
                    JasperCompileManager.compileReport(stream);

            JRBeanCollectionDataSource dataSource =
                    new JRBeanCollectionDataSource(roleList);

            JasperPrint jasperPrint =
                    JasperFillManager.fillReport(
                            jasperReport,
                            new HashMap<String, Object>(),
                            dataSource
                    );

            return JasperExportManager.exportReportToPdf(jasperPrint);
        }
    }
}

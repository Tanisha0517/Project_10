
package com.rays.ctl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.dto.RoleDTO;
import com.rays.dto.UserDTO;
import com.rays.service.ReportService;
import com.rays.service.RoleServiceInt;
import com.rays.service.UserServiceInt;

@RestController
public class ReportCtl {

    @Autowired
    private UserServiceInt userService;

    @Autowired
    private RoleServiceInt roleService;

    @Autowired
    private ReportService reportService;

    // User Report API
    @GetMapping(value = "/User/report",
            produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> generateUserReport()
            throws Exception {

        List<UserDTO> userList =
                userService.search(new UserDTO(), null);

        byte[] pdf =
                reportService.generateUserReport(userList);

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_PDF);

        headers.setContentDispositionFormData(
                "attachment", "UserListReport.pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdf);
    }

    // Role Report API
    @GetMapping(value = "/Role/report",
            produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> generateRoleReport()
            throws Exception {

        List<RoleDTO> roleList =
                roleService.search(new RoleDTO(), null);

        byte[] pdf =
                reportService.generateRoleReport(roleList);

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_PDF);

        headers.setContentDispositionFormData(
                "attachment", "RoleReport.pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdf);
    }
}

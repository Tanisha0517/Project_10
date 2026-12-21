
package com.rays.common;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

public abstract class BaseReportCtl {

    protected ResponseEntity<byte[]> getPdfResponse(
            byte[] pdf, String fileName) {

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_PDF);

        headers.setContentDispositionFormData(
                "attachment", fileName);

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdf);
    }
}

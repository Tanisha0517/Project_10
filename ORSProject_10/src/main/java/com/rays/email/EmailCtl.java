
package com.rays.email;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("Email")
public class EmailCtl {

    @Autowired
    private EmailServiceInt emailService;

    @PostMapping("send")
    public String send(@RequestBody EmailMessage email) {

        emailService.send(email);

        return "Email sent successfully";
    }
}

package com.salessavy;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ApiTesting {
    
    @GetMapping("/test")
    @ResponseBody
    public String testing() {
        return "Hi nblkn s";
    }
}

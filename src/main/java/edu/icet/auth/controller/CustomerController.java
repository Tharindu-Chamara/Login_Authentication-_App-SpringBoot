package edu.icet.auth.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class CustomerController {

    @GetMapping("/data")
    public String getData(){
        return "Api Call Success";
    }

    @GetMapping("/token")
    public CsrfToken getToken(HttpServletRequest request){
        return(CsrfToken) request.getAttribute("_csrf");
    }
}

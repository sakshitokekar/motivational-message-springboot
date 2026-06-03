package com.sakshitokekar.MotivationalMessage;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;

@RestController
public class AuthController {

    @GetMapping("/check")
    public String check(Authentication auth) {
        return auth.getName();
    }
}

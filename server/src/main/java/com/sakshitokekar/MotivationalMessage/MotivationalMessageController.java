package com.sakshitokekar.MotivationalMessage;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
public class MotivationalMessageController {

    @Autowired
    MotivationalMessageService mms;

    @GetMapping("/gm")
    public String gm() {
        return mms.gm();
    }

    @GetMapping("/ab")
    public String ab() {
        return mms.ab();
    }
}

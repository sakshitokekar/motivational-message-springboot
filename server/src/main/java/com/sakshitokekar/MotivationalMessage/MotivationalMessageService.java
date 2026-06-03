package com.sakshitokekar.MotivationalMessage;

import org.springframework.stereotype.Service;

@Service
public class MotivationalMessageService {

    public String ab() {
        return "App by Sakshi Tokekar";
    }

    public String gm() {
        String msgs[] = {
            "Success is not final; failure is not fatal: It is the courage to continue that counts.",
            "Success usually comes to those who are too busy looking for it",
            "Don't let yesterday take up too much of today.",
            "Experience is a hard teacher because she gives the test first, the lesson afterwards.",
            "Either you run the day or the day runs you.",
            "Setting goals is the first step in turning the invisible into the visible",
            "A witty woman is a treasure; a witty beauty is a power.",
            "He who conquers himself is the mightiest warrior",
            "Be a positive energy trampoline – absorb what you need and rebound more back",
            "Opportunities don't happen, you create them.",
            "Be a warrior, not a worrier"
        };

        int r = (int)(Math.random() * msgs.length);
        return msgs[r];
    }
}

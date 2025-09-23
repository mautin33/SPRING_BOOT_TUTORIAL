package com.mycode.demo;

import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach{

    @Override
    public String getDailyWorkOut(){
        return "Practice fast bowling for <b>15minutes</b>";
    }
}

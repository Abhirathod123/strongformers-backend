package com.planner.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // <-- 'exclude' को हटा दें
public class MeetingPlannerBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(MeetingPlannerBackendApplication.class, args);
    }

}
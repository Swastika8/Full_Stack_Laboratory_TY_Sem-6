package com.swastika.helloswastika;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GreetingService {

    private final String studentName;

    public GreetingService(@Value("${app.student-name}") String studentName) {
        this.studentName = studentName;
    }

    public String getGreeting() {
        return "Hello, " + studentName + "!";
    }
}

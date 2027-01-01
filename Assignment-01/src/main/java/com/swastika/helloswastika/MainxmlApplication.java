package com.swastika.helloswastika;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainxmlApplication {

    public static void main(String[] args) {
        // Load the Spring container from our XML bean configuration.
        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("beans.xml")) {

            // Retrieve and use the bean managed by the container.
            GreetingService1 greetingService =
                    context.getBean("greetingService1", GreetingService1.class);

            String message = greetingService.greet("Swastika");
            System.out.println(message);
        }
    }
}

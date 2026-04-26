package org.example;

import org.example.config.AppConfig;
import org.example.controller.UserController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello, World!");
        ApplicationContext applicationContext= new AnnotationConfigApplicationContext(AppConfig.class);
        UserController controller=applicationContext.getBean(UserController.class);
        controller.createUser("Alice");
        controller.listUser();
    }
}
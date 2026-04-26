package org.example.config;

import org.example.db.DatabaseConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.example")
public class AppConfig {


    @Bean(initMethod = "init",destroyMethod = "cleanup")
    public DatabaseConnection databaseConnection(){
        return new DatabaseConnection();
    }
}

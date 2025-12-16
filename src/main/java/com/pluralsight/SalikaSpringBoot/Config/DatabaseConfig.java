package com.pluralsight.SalikaSpringBoot.Config;

import org.apache.commons.dbcp2.BasicDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConfig {
    private BasicDataSource basicDataSource;


    @Bean
    public BasicDataSource getBasicDataSource() {
        return basicDataSource;
    }

    public DatabaseConfig() {
        String url = "jdbc:mysql://localhost:3306/sakila";
        String username = "root";
        String password = "yearup";

        this.basicDataSource = new BasicDataSource();
        this.basicDataSource.setUrl(url);
        this.basicDataSource.setPassword(password);
        this.basicDataSource.setPassword(password);
    }

}

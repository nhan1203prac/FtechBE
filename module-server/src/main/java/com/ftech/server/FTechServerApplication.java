package com.ftech.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaAuditing
@ComponentScan(basePackages = {"com.ftech"})
@EntityScan(basePackages = {
        "com.ftech.auth.entity",
        "com.ftech.qtht.entity",
        "com.ftech.dmdc.entity",

})
@EnableJpaRepositories(basePackages = {
        "com.ftech.auth.repository",
        "com.ftech.qtht.repository",
        "com.ftech.dmdc.repository"

})
public class FTechServerApplication {

    public static void main(String[] args) {
        System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(FTechServerApplication.class, args);
    }
}

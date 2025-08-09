package com.cashin.capmt.serverdiscorvery;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServerDiscorveryApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServerDiscorveryApplication.class, args);

    }

}

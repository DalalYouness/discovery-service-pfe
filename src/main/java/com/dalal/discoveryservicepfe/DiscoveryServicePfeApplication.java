package com.dalal.discoveryservicepfe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class DiscoveryServicePfeApplication {

    public static void main(String[] args) {
        SpringApplication.run(DiscoveryServicePfeApplication.class, args);
    }

}

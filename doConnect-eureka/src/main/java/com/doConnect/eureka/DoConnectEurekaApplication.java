package com.doConnect.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;


@SpringBootApplication
@EnableEurekaServer
public class DoConnectEurekaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DoConnectEurekaApplication.class, args);
	}

}

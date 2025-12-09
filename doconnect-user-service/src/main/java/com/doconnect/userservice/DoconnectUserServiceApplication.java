package com.doconnect.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.h2.tools.Server;

@SpringBootApplication
public class DoconnectUserServiceApplication {

	public static void main(String[] args) throws Exception {
		try {
			// declare tcpServer inside the try so the variable is effectively final for the lambda
			Server tcpServer = Server.createTcpServer("-tcp", "-tcpAllowOthers", "-tcpPort", "9092").start();
			System.out.println("Started H2 TCP server on port 9092");
			Runtime.getRuntime().addShutdownHook(new Thread(() -> {
				if (tcpServer != null) tcpServer.stop();
			}));
		} catch (Exception ex) {
			// port already in use or failed to bind – assume an H2 server is already running and proceed
			System.out.println("H2 TCP server not started by this process (port 9092 may already be in use): " + ex.getMessage());
		}

		SpringApplication.run(DoconnectUserServiceApplication.class, args);
	}

}
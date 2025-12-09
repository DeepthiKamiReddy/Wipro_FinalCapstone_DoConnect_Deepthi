package com.doconnect.userservice;

import org.springframework.context.annotation.Configuration;

@Configuration
public class H2ServerConfig {
    // Intentionally left blank. H2 TCP server is started from the application's main() to
    // guarantee it is up before Spring Boot initializes the DataSource. This prevents
    // duplicate attempts to bind the TCP port 9092 which caused Address already in use errors.
}
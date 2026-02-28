package com.expense.tracker.config;

import org.h2.tools.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.EventListener;

import java.sql.SQLException;

@Configuration
public class H2ServerConfig {

    private Server tcpServer;

    @Bean(initMethod = "start", destroyMethod = "stop")
    public Server h2TcpServer() throws SQLException {
        tcpServer = Server.createTcpServer("-tcp", "-tcpAllowOthers", "-tcpPort", "9092");
        return tcpServer;
    }

    @EventListener(ContextClosedEvent.class)
    public void stopServer() {
        if (tcpServer != null) {
            tcpServer.stop();
        }
    }
}


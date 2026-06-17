package com.doraemon.ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.web.embedded.tomcat.TomcatProtocolHandlerCustomizer;
import java.util.concurrent.Executors;

@SpringBootApplication
public class DoraemonAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(DoraemonAiApplication.class, args);
    }
    @Bean
    public TomcatProtocolHandlerCustomizer<?> protocolHandlerCustomizer() {
        return protocolHandler -> {
            protocolHandler.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
        };
    }
}
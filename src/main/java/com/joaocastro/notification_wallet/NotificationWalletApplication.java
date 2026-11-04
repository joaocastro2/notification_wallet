package com.joaocastro.notification_wallet;

import com.joaocastro.notification_wallet.config.NotificationMailProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableConfigurationProperties(NotificationMailProperties.class)
public class NotificationWalletApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotificationWalletApplication.class, args);
    }

}

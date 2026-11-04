package com.joaocastro.notification_wallet.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "notification.mail")
public record NotificationMailProperties(
        String from,
        String fromName,
        String replyTo,
        String defaultRecipient
) {
}

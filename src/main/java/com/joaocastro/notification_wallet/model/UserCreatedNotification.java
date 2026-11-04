package com.joaocastro.notification_wallet.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserCreatedNotification(
        UUID userId,
        String userName,
        String userMail,
        LocalDateTime createdAt
) {
}

package com.joaocastro.notification_wallet.strategy;

import com.joaocastro.notification_wallet.model.UserCreatedNotification;
import com.joaocastro.notification_wallet.service.EmailSender;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class UserCreatedEmailStrategyTest {

    @Mock
    private EmailSender emailSender;
    @InjectMocks
    private UserCreatedEmailStrategy strategy;

    @Test
    void shouldSendWelcomeEmail() {
        UserCreatedNotification notification = new UserCreatedNotification(
                UUID.randomUUID(), "Alice", "alice@example.com", LocalDateTime.now());

        strategy.sendEmail(notification);

        verify(emailSender).send(
                eq("user-created"),
                eq("Bem-vindo ao Wallet"),
                eq("alice@example.com"),
                eq(Map.of("userName", "Alice", "userMail", "alice@example.com"))
        );
    }
}

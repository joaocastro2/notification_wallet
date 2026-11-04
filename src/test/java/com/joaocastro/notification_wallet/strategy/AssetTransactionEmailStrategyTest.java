package com.joaocastro.notification_wallet.strategy;

import com.joaocastro.notification_wallet.config.NotificationMailProperties;
import com.joaocastro.notification_wallet.dto.TransactionType;
import com.joaocastro.notification_wallet.model.TransactionCreatedNotification;
import com.joaocastro.notification_wallet.service.EmailSender;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AssetTransactionEmailStrategyTest {

    @Mock
    private EmailSender emailSender;
    @Mock
    private NotificationMailProperties properties;
    @InjectMocks
    private AssetTransactionEmailStrategy strategy;

    @Test
    void shouldSendTransactionEmailToDefaultRecipient() {
        TransactionCreatedNotification notification = notification();
        whenDefaultRecipient("notifications@wallet.com");

        strategy.sendEmail(notification);

        verify(emailSender).send(
                eq("transaction-created"),
                eq("Notificação de Transação - Wallet"),
                eq("notifications@wallet.com"),
                eq(variables(notification))
        );
    }

    @Test
    void shouldSendTransactionEmailToCustomRecipient() {
        TransactionCreatedNotification notification = notification();

        strategy.sendEmail(notification, "investidor@exemplo.com");

        verify(emailSender).send(
                eq("transaction-created"),
                eq("Notificação de Transação - Wallet"),
                eq("investidor@exemplo.com"),
                eq(variables(notification))
        );
    }

    private void whenDefaultRecipient(String recipient) {
        org.mockito.Mockito.when(properties.defaultRecipient()).thenReturn(recipient);
    }

    private TransactionCreatedNotification notification() {
        return new TransactionCreatedNotification(
                UUID.randomUUID(), "PETR4", TransactionType.BUY, BigDecimal.TEN,
                BigDecimal.valueOf(35.5), BigDecimal.valueOf(355), LocalDateTime.now());
    }

    private Map<String, Object> variables(TransactionCreatedNotification notification) {
        return Map.of(
                "transactionId", notification.transactionId(),
                "assetSymbol", notification.assetSymbol(),
                "type", notification.type(),
                "quantity", notification.quantity(),
                "unitPrice", notification.unitPrice(),
                "totalValue", notification.totalValue(),
                "createdAt", notification.createdAt()
        );
    }
}

package com.joaocastro.notification_wallet.service;

import com.joaocastro.notification_wallet.dto.TransactionCreatedDto;
import com.joaocastro.notification_wallet.dto.TransactionCreatedEvent;
import com.joaocastro.notification_wallet.dto.TransactionType;
import com.joaocastro.notification_wallet.dto.UserCreatedDto;
import com.joaocastro.notification_wallet.dto.UserCreatedEvent;
import com.joaocastro.notification_wallet.mapper.NotificationMapper;
import com.joaocastro.notification_wallet.model.TransactionCreatedNotification;
import com.joaocastro.notification_wallet.model.UserCreatedNotification;
import com.joaocastro.notification_wallet.strategy.AssetTransactionEmailStrategy;
import com.joaocastro.notification_wallet.strategy.UserCreatedEmailStrategy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NotificationConsumerTest {

    @Mock
    private UserCreatedEmailStrategy userCreatedEmailStrategy;
    @Mock
    private AssetTransactionEmailStrategy assetTransactionEmailStrategy;
    @Mock
    private NotificationMapper notificationMapper;
    @InjectMocks
    private NotificationConsumer notificationConsumer;

    @Test
    void shouldMapAndDelegateUserCreatedEvent() {
        UserCreatedEvent event = new UserCreatedEvent(UUID.randomUUID(), "Alice", "alice@example.com", LocalDateTime.now());
        UserCreatedNotification notification = new UserCreatedNotification(
                event.userId(), event.userName(), event.userMail(), event.createdAt());
        when(notificationMapper.toNotification(event)).thenReturn(notification);

        notificationConsumer.consumeUserCreated(event);

        verify(userCreatedEmailStrategy).sendEmail(notification);
    }

    @Test
    void shouldMapAndDelegateUserCreatedDto() {
        UserCreatedDto dto = new UserCreatedDto(UUID.randomUUID(), "Bob", "bob@example.com", LocalDateTime.now());
        UserCreatedNotification notification = new UserCreatedNotification(
                dto.userId(), dto.userName(), dto.userMail(), dto.createdAt());
        when(notificationMapper.toNotification(dto)).thenReturn(notification);

        notificationConsumer.consumeUserCreated(dto);

        verify(userCreatedEmailStrategy).sendEmail(notification);
    }

    @Test
    void shouldMapAndDelegateTransactionEvent() {
        TransactionCreatedEvent event = transactionEvent();
        TransactionCreatedNotification notification = transactionNotification(event);
        when(notificationMapper.toNotification(event)).thenReturn(notification);

        notificationConsumer.consumeAssetTransaction(event);

        verify(assetTransactionEmailStrategy).sendEmail(notification);
    }

    @Test
    void shouldMapAndDelegateTransactionDto() {
        TransactionCreatedDto dto = new TransactionCreatedDto(
                UUID.randomUUID(), "VALE3", TransactionType.SELL, BigDecimal.TEN,
                BigDecimal.valueOf(60), BigDecimal.valueOf(600), LocalDateTime.now());
        TransactionCreatedNotification notification = new TransactionCreatedNotification(
                dto.transactionId(), dto.assetSymbol(), dto.type(), dto.quantity(),
                dto.unitPrice(), dto.totalValue(), dto.createdAt());
        when(notificationMapper.toNotification(dto)).thenReturn(notification);

        notificationConsumer.consumeAssetTransaction(dto);

        verify(assetTransactionEmailStrategy).sendEmail(notification);
    }

    private TransactionCreatedEvent transactionEvent() {
        return new TransactionCreatedEvent(
                UUID.randomUUID(), "PETR4", TransactionType.BUY, BigDecimal.TEN,
                BigDecimal.valueOf(35.50), BigDecimal.valueOf(355), LocalDateTime.now());
    }

    private TransactionCreatedNotification transactionNotification(TransactionCreatedEvent event) {
        return new TransactionCreatedNotification(
                event.transactionId(), event.assetSymbol(), event.type(), event.quantity(),
                event.unitPrice(), event.totalValue(), event.createdAt());
    }
}

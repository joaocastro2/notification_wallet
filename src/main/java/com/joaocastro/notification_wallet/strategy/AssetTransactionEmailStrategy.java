package com.joaocastro.notification_wallet.strategy;

import com.joaocastro.notification_wallet.config.NotificationMailProperties;
import com.joaocastro.notification_wallet.model.TransactionCreatedNotification;
import com.joaocastro.notification_wallet.service.EmailSender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class AssetTransactionEmailStrategy {

    private final EmailSender emailSender;
    private final NotificationMailProperties properties;

    public void sendEmail(TransactionCreatedNotification notification) {
        sendEmail(notification, properties.defaultRecipient());
    }

    public void sendEmail(TransactionCreatedNotification notification, String recipient) {
        log.info("Processando envio de e-mail para transação: transactionId={}, recipient={}",
                notification.transactionId(), recipient);
        emailSender.send(
                "transaction-created",
                "Notificação de Transação - Wallet",
                recipient,
                Map.of(
                        "transactionId", notification.transactionId(),
                        "assetSymbol", notification.assetSymbol(),
                        "type", notification.type(),
                        "quantity", notification.quantity(),
                        "unitPrice", notification.unitPrice(),
                        "totalValue", notification.totalValue(),
                        "createdAt", notification.createdAt()
                )
        );
    }
}

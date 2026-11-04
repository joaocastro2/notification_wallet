package com.joaocastro.notification_wallet.model;

import com.joaocastro.notification_wallet.dto.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransactionCreatedNotification(
        UUID transactionId,
        String assetSymbol,
        TransactionType type,
        BigDecimal quantity,
        BigDecimal unitPrice,
        BigDecimal totalValue,
        LocalDateTime createdAt
) {
}

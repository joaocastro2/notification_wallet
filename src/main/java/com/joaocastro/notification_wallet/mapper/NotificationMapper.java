package com.joaocastro.notification_wallet.mapper;

import com.joaocastro.notification_wallet.dto.TransactionCreatedDto;
import com.joaocastro.notification_wallet.dto.TransactionCreatedEvent;
import com.joaocastro.notification_wallet.dto.UserCreatedDto;
import com.joaocastro.notification_wallet.dto.UserCreatedEvent;
import com.joaocastro.notification_wallet.model.TransactionCreatedNotification;
import com.joaocastro.notification_wallet.model.UserCreatedNotification;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public UserCreatedNotification toNotification(UserCreatedEvent event) {
        return new UserCreatedNotification(event.userId(), event.userName(), event.userMail(), event.createdAt());
    }

    public UserCreatedNotification toNotification(UserCreatedDto dto) {
        return new UserCreatedNotification(dto.userId(), dto.userName(), dto.userMail(), dto.createdAt());
    }

    public TransactionCreatedNotification toNotification(TransactionCreatedEvent event) {
        return new TransactionCreatedNotification(
                event.transactionId(), event.assetSymbol(), event.type(), event.quantity(),
                event.unitPrice(), event.totalValue(), event.createdAt()
        );
    }

    public TransactionCreatedNotification toNotification(TransactionCreatedDto dto) {
        return new TransactionCreatedNotification(
                dto.transactionId(), dto.assetSymbol(), dto.type(), dto.quantity(),
                dto.unitPrice(), dto.totalValue(), dto.createdAt()
        );
    }
}

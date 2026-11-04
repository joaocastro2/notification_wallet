package com.joaocastro.notification_wallet.strategy;

import com.joaocastro.notification_wallet.model.UserCreatedNotification;
import com.joaocastro.notification_wallet.service.EmailSender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserCreatedEmailStrategy {

    private final EmailSender emailSender;

    public void sendEmail(UserCreatedNotification notification) {
        log.info("Processando envio de e-mail de boas-vindas: userId={}, email={}",
                notification.userId(), notification.userMail());
        emailSender.send(
                "user-created",
                "Bem-vindo ao Wallet",
                notification.userMail(),
                Map.of("userName", notification.userName(), "userMail", notification.userMail())
        );
    }
}

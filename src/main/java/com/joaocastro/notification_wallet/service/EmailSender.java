package com.joaocastro.notification_wallet.service;

import com.joaocastro.notification_wallet.config.NotificationMailProperties;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class EmailSender {

    private static final String DEFAULT_FROM = "no-reply@wallet.com";

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;
    private final NotificationMailProperties properties;

    public void send(String template, String subject, String recipient, Map<String, Object> variables) {
        String targetRecipient = recipientOrDefault(recipient);

        try {
            Context context = new Context();
            variables.forEach(context::setVariable);
            String htmlContent = templateEngine.process(template, context);

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, StandardCharsets.UTF_8.name());
            configureHeaders(helper, targetRecipient);
            helper.setSubject(subject);
            helper.setText(htmlContent, true);

            mailSender.send(message);
            log.info("E-mail '{}' enviado com sucesso para {}", subject, targetRecipient);
        } catch (MessagingException | MailException | UnsupportedEncodingException exception) {
            log.error("Erro ao enviar e-mail '{}' para {}: {}", subject, targetRecipient, exception.getMessage(), exception);
            throw new IllegalStateException("Falha ao enviar e-mail para: " + targetRecipient, exception);
        }
    }

    private void configureHeaders(MimeMessageHelper helper, String recipient)
            throws MessagingException, UnsupportedEncodingException {
        String sender = valueOrDefault(properties.from(), DEFAULT_FROM);
        if (hasText(properties.fromName())) {
            helper.setFrom(sender, properties.fromName());
        } else {
            helper.setFrom(sender);
        }
        if (hasText(properties.replyTo())) {
            helper.setReplyTo(properties.replyTo());
        }
        helper.setTo(recipient);
    }

    private String recipientOrDefault(String recipient) {
        return hasText(recipient) ? recipient : properties.defaultRecipient();
    }

    private String valueOrDefault(String value, String fallback) {
        return hasText(value) ? value : fallback;
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}

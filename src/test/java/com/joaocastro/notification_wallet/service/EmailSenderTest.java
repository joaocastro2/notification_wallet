package com.joaocastro.notification_wallet.service;

import com.joaocastro.notification_wallet.config.NotificationMailProperties;
import jakarta.mail.Session;
import jakarta.mail.internet.MimeMessage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.MailSendException;
import org.springframework.mail.javamail.JavaMailSender;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.util.Map;
import java.util.Properties;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmailSenderTest {

    @Mock
    private JavaMailSender mailSender;
    @Mock
    private TemplateEngine templateEngine;
    @Mock
    private NotificationMailProperties properties;
    @InjectMocks
    private EmailSender emailSender;

    @Test
    void deveRenderizarEEnviarEmailHtml_QuandoDadosForemValidos() throws Exception {
        // ARRANGE
        MimeMessage message = new MimeMessage(Session.getInstance(new Properties()));
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(templateEngine.process(eq("user-created"), any(Context.class))).thenReturn("<html>ok</html>");
        when(properties.from()).thenReturn("no-reply@wallet.com");
        when(properties.fromName()).thenReturn("Wallet");
        when(properties.replyTo()).thenReturn("");

        // ACT
        emailSender.send("user-created", "Bem-vindo", "user@example.com", Map.of("userName", "Alice"));

        // ASSERT
        verify(mailSender).send(message);
        assertThat(message.getSubject()).isEqualTo("Bem-vindo");
        assertThat(message.getFrom()[0].toString()).isEqualTo("Wallet <no-reply@wallet.com>");
        assertThat(message.getRecipients(MimeMessage.RecipientType.TO)[0].toString())
                .isEqualTo("user@example.com");
        verify(templateEngine).process(eq("user-created"), any(Context.class));
    }

    @Test
    void deveUsarDestinatarioPadrao_QuandoDestinatarioNaoForInformado() throws Exception {
        // ARRANGE
        MimeMessage message = new MimeMessage(Session.getInstance(new Properties()));
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(templateEngine.process(eq("user-created"), any(Context.class))).thenReturn("<html>ok</html>");
        when(properties.defaultRecipient()).thenReturn("notifications@wallet.com");
        when(properties.from()).thenReturn("");
        when(properties.fromName()).thenReturn("");
        when(properties.replyTo()).thenReturn("");

        // ACT
        emailSender.send("user-created", "Bem-vindo", " ", Map.of());

        // ASSERT
        verify(mailSender).send(message);
        assertThat(message.getRecipients(MimeMessage.RecipientType.TO)[0].toString())
                .isEqualTo("notifications@wallet.com");
    }

    @Test
    void deveLancarIllegalStateException_QuandoEnvioFalhar() {
        // ARRANGE
        MimeMessage message = new MimeMessage(Session.getInstance(new Properties()));
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(templateEngine.process(eq("user-created"), any(Context.class))).thenReturn("<html>ok</html>");
        when(properties.from()).thenReturn("no-reply@wallet.com");
        when(properties.fromName()).thenReturn("");
        doThrow(new MailSendException("SMTP error")).when(mailSender).send(message);

        // ACT & ASSERT
        assertThatThrownBy(() -> emailSender.send(
                "user-created", "Bem-vindo", "user@example.com", Map.of()))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Falha ao enviar e-mail");
    }
}

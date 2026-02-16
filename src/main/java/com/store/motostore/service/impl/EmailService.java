package com.store.motostore.service.impl;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class EmailService {
    private static final Logger LOGGER = Logger.getLogger(EmailService.class.getName());

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // Send verification email
    public void sendVerificationEmail(String to, String verificationCode, String fullname) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject("Bienvenido a MotoStore");

            String htmlContent = "<html>"
                    + "<body style='font-family: Arial, sans-serif; background-color: #f4f4f4; padding: 20px;'>"
                    + "<div style='max-width: 600px; margin: auto; background: #ffffff; padding: 30px; border-radius: 10px; box-shadow: 0px 0px 15px #cccccc;'>"
                    + "<div style='text-align: center; margin-bottom: 20px;'>"
                    + "<h1 style='color: #d32f2f; margin: 0;'>🏍️ MotoStore</h1>"
                    + "<p style='color: #666; margin: 5px 0;'>Tu tienda de motocicletas y accesorios</p>"
                    + "</div>"
                    + "<h2 style='color: #333; text-align: center;'>¡Bienvenido/a, " + fullname + "!</h2>"
                    + "<p style='color: #555; text-align: center; line-height: 1.6;'>Gracias por registrarte en MotoStore. Estamos emocionados de tenerte con nosotros.</p>"
                    + "<p style='color: #555; text-align: center;'>Para completar tu registro, verifica tu correo con el siguiente código:</p>"
                    + "<div style='background: #f8f9fa; padding: 20px; border-radius: 8px; text-align: center; margin: 20px 0;'>"
                    + "<h3 style='color: #d32f2f; font-size: 32px; margin: 0; letter-spacing: 5px;'>" + verificationCode + "</h3>"
                    + "</div>"
                    + "<p style='color: #999; text-align: center; font-size: 12px;'>Este código expirará en 2 minutos.</p>"
                    + "<p style='color: #555; text-align: center; margin-top: 30px;'>¡Prepárate para descubrir las mejores motos y accesorios!</p>"
                    + "<p style='color: #d32f2f; text-align: center; font-weight: bold; margin-top: 20px;'>Equipo MotoStore</p>"
                    + "</div>"
                    + "</body>"
                    + "</html>";

            helper.setText(htmlContent, true);
            mailSender.send(message);
        } catch (MessagingException e) {
            LOGGER.severe("Error enviando email de verificación: " + e.getMessage());
        }
    }

    // Send password reset email
    public void sendPasswordResetEmail(String to, String verificationCode, String fullname) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject("Restablecimiento de contraseña - MotoStore");

            String htmlContent = "<html>"
                    + "<body style='font-family: Arial, sans-serif; background-color: #f4f4f4; padding: 20px;'>"
                    + "<div style='max-width: 600px; margin: auto; background: #ffffff; padding: 30px; border-radius: 10px; box-shadow: 0px 0px 15px #cccccc;'>"
                    + "<div style='text-align: center; margin-bottom: 20px;'>"
                    + "<h1 style='color: #d32f2f; margin: 0;'>🏍️ MotoStore</h1>"
                    + "</div>"
                    + "<h2 style='color: #333; text-align: center;'>Hola, " + fullname + "!</h2>"
                    + "<p style='color: #555; text-align: center; line-height: 1.6;'>Recibimos una solicitud para restablecer tu contraseña.</p>"
                    + "<p style='color: #555; text-align: center;'>Usa el siguiente código de verificación:</p>"
                    + "<div style='background: #fff3e0; padding: 20px; border-radius: 8px; text-align: center; margin: 20px 0; border: 2px solid #ff9800;'>"
                    + "<h3 style='color: #ff6f00; font-size: 32px; margin: 0; letter-spacing: 5px;'>" + verificationCode + "</h3>"
                    + "</div>"
                    + "<p style='color: #999; text-align: center; font-size: 12px;'>Este código expirará en 10 minutos.</p>"
                    + "<p style='color: #555; text-align: center; margin-top: 20px;'>Si no solicitaste este cambio, ignora este mensaje.</p>"
                    + "<p style='color: #d32f2f; text-align: center; font-weight: bold; margin-top: 30px;'>Equipo MotoStore</p>"
                    + "</div>"
                    + "</body>"
                    + "</html>";

            helper.setText(htmlContent, true);
            mailSender.send(message);
        } catch (MessagingException e) {
            LOGGER.severe("Error enviando email de reset: " + e.getMessage());
        }
    }

    // Notification Login
    public void sendLoginNotificationEmail(String to, String fullname) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject("Nuevo inicio de sesión - MotoStore");

            String htmlContent = "<html>"
                    + "<body style='font-family: Arial, sans-serif; background-color: #f4f4f4; padding: 20px;'>"
                    + "<div style='max-width: 600px; margin: auto; background: #ffffff; padding: 30px; border-radius: 10px; box-shadow: 0px 0px 15px #cccccc;'>"
                    + "<div style='text-align: center; margin-bottom: 20px;'>"
                    + "<h1 style='color: #d32f2f; margin: 0;'>🏍️ MotoStore</h1>"
                    + "</div>"
                    + "<h2 style='color: #333; text-align: center;'>¡Hola, " + fullname + "!</h2>"
                    + "<p style='color: #555; text-align: center; line-height: 1.6;'>Detectamos un nuevo inicio de sesión en tu cuenta de MotoStore.</p>"
                    + "<p style='color: #555; text-align: center;'>Si fuiste tú, puedes ignorar este mensaje.</p>"
                    + "<div style='background: #ffebee; padding: 15px; border-radius: 8px; margin: 20px 0; border-left: 4px solid #d32f2f;'>"
                    + "<p style='color: #c62828; margin: 0; font-weight: bold;'>⚠️ Si no fuiste tú, cambia tu contraseña inmediatamente.</p>"
                    + "</div>"
                    + "<p style='color: #d32f2f; text-align: center; font-weight: bold; margin-top: 30px;'>Equipo MotoStore</p>"
                    + "</div>"
                    + "</body>"
                    + "</html>";

            helper.setText(htmlContent, true);
            mailSender.send(message);
        } catch (MessagingException e) {
            LOGGER.severe("Error enviando notificación de login: " + e.getMessage());
        }
    }

    // Notification Created new Profile
    public void sendProfileCreatedNotificationEmail(String to, String fullname) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject("Cuenta creada exitosamente - MotoStore");

            String htmlContent = "<html>"
                    + "<body style='font-family: Arial, sans-serif; background-color: #f4f4f4; padding: 20px;'>"
                    + "<div style='max-width: 600px; margin: auto; background: #ffffff; padding: 30px; border-radius: 10px; box-shadow: 0px 0px 15px #cccccc;'>"
                    + "<div style='text-align: center; margin-bottom: 20px;'>"
                    + "<h1 style='color: #d32f2f; margin: 0;'>🏍️ MotoStore</h1>"
                    + "</div>"
                    + "<h2 style='color: #333; text-align: center;'>¡Hola, " + fullname + "!</h2>"
                    + "<p style='color: #555; text-align: center; line-height: 1.6;'>Tu cuenta ha sido creada exitosamente en MotoStore.</p>"
                    + "<p style='color: #555; text-align: center;'>Ya puedes explorar nuestro catálogo de motocicletas y accesorios.</p>"
                    + "<div style='background: #e8f5e9; padding: 20px; border-radius: 8px; margin: 20px 0; text-align: center;'>"
                    + "<p style='color: #2e7d32; margin: 0; font-weight: bold;'>✓ ¡Bienvenido a la familia MotoStore!</p>"
                    + "</div>"
                    + "<p style='color: #555; text-align: center;'>Si no solicitaste esta cuenta, contáctanos de inmediato.</p>"
                    + "<p style='color: #d32f2f; text-align: center; font-weight: bold; margin-top: 30px;'>Equipo MotoStore</p>"
                    + "</div>"
                    + "</body>"
                    + "</html>";

            helper.setText(htmlContent, true);
            mailSender.send(message);
        } catch (MessagingException e) {
            LOGGER.severe("Error enviando notificación de perfil creado: " + e.getMessage());
        }
    }

}

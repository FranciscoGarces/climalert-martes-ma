package org.example.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService implements IEmailService{

    @Value("${spring.mail.username}")
    private String mailUsername;
    private final JavaMailSender javaMailSender;

    public EmailService(JavaMailSender javaMailSender ){
      this.javaMailSender = javaMailSender;
    }
    @Override
    public Boolean enviar(String destino, String mensaje) {
      try{

        SimpleMailMessage mail = new SimpleMailMessage();

        mail.setFrom(mailUsername);
        mail.setTo(destino);
        mail.setSubject("Notificacion Climalert");
        mail.setText(mensaje);

        javaMailSender.send(mail);
        return true;
      } catch (MailException e){
        System.out.println("Error enviando mail a " + destino + ": " + e.getMessage());
        return false;
      }
    }
}

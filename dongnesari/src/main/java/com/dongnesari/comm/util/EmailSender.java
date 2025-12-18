package com.dongnesari.comm.util;

import java.util.Properties;
import java.util.Random;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class EmailSender {

    // 인증 코드 생성 (6자리 숫자)
    public static String generateCode() {
        Random random = new Random();
        int code = 100000 + random.nextInt(900000); // 100000~999999
        return String.valueOf(code);
    }

    public static void sendEmail(String verificationCode, String recipientEmail) throws AddressException {
        final String senderEmail = PropertyReader.getSenderEmail();
        final String senderPassword = PropertyReader.getSenderPassword();

        String subject = "회원가입 이메일 인증 코드";

        // SMTP 서버 설정
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // 세션 생성
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, senderPassword);
            }
        });

        try {
            // 메시지 구성
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(senderEmail, "동네살이"));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(recipientEmail));
            message.setSubject(subject);
            // 윤현준 코드 시작
            // ✨ HTML 형식 본문
            message.setContent(
              "<div style='font-family:Arial, sans-serif; padding:20px; border:1px solid #ddd; border-radius:10px; max-width:400px; margin:auto;'>"
            + "<h2 style='color:#3b82f6;'>[동네살이]</h2>"
            + "<p style='font-size:16px;'>안녕하세요 😊<br>아래 인증코드를 입력해 주세요:</p>"
            + "<div style='text-align:center; font-size:24px; font-weight:bold; margin:20px 0; color:#10b981;'>"
            + verificationCode
            + "</div>"
            + "<p style='font-size:12px; color:#888;'>본 메일은 인증용이며, 타인에게 공유하지 마세요.</p>"
            + "</div>",
            "text/html; charset=UTF-8"
            );
            // 윤현준 코드 끝

            // 전송
            Transport.send(message);
            System.out.println("이메일 전송 성공! 인증코드: " + verificationCode);
        } catch (AddressException e) {
            throw new AddressException();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void sendEmailForIdFind(String verificationCode, String recipientEmail) throws AddressException {
        final String senderEmail = PropertyReader.getSenderEmail();
        final String senderPassword = PropertyReader.getSenderPassword();

        String subject = "동네살이 인증 코드";

        // SMTP 서버 설정
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // 세션 생성
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, senderPassword);
            }
        });

        try {
            // 메시지 구성
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(senderEmail, "동네살이"));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(recipientEmail));
            message.setSubject(subject);
         // 윤현준 코드 시작
            // ✨ HTML 형식 본문
            message.setContent(
              "<div style='font-family:Arial, sans-serif; padding:20px; border:1px solid #ddd; border-radius:10px; max-width:400px; margin:auto;'>"
            + "<h2 style='color:#3b82f6;'>[동네살이]</h2>"
            + "<p style='font-size:16px;'>안녕하세요 😊<br>아래 인증코드를 입력해 주세요:</p>"
            + "<div style='text-align:center; font-size:24px; font-weight:bold; margin:20px 0; color:#10b981;'>"
            + verificationCode
            + "</div>"
            + "<p style='font-size:12px; color:#888;'>본 메일은 인증용이며, 타인에게 공유하지 마세요.</p>"
            + "</div>",
            "text/html; charset=UTF-8"
            );
            // 윤현준 코드 끝

            // 전송
            Transport.send(message);
            
                        
            
            System.out.println("이메일 전송 성공! 인증코드: " + verificationCode);
        } catch (AddressException e) {
            throw new AddressException();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }   
}
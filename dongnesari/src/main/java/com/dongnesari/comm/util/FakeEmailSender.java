package com.dongnesari.comm.util;

import java.util.Random;

import javax.mail.internet.AddressException;

public class FakeEmailSender {

    // 인증 코드 생성 (6자리 숫자)
    public static String generateCode() {
        Random random = new Random();
        int code = 100000 + random.nextInt(900000); // 100000~999999
        return String.valueOf(code);
    }

    public static void sendEmail(String verificationCode, String recipientEmail) throws AddressException {
    	System.out.println("이메일 전송 성공! 인증코드: " + verificationCode);
    }
    
    public static void sendEmailForIdFind(String verificationCode, String recipientEmail) throws AddressException {
    	System.out.println("이메일 전송 성공! 인증코드: " + verificationCode);
    }   
}
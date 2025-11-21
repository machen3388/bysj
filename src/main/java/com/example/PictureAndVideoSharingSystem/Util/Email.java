package com.example.PictureAndVideoSharingSystem.Util;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

public class Email {

    public static void sendEmail(String to, String subject, String body, boolean isHtml) {
        // 发件人邮箱（必须开启 SMTP）
        final String from = "3177668199@qq.com";
        final String password = "gbvweynjysspdeja";

        // QQ邮箱 SMTP 服务器设置
        String host = "smtp.qq.com";
        int port = 587;

        // 配置属性
        Properties props = new Properties();
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", port);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true"); // 启用 TLS 加密

        // 创建认证器
        Authenticator auth = new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        };

        // 创建会话
        Session session = Session.getInstance(props, auth);

        try {
            // 创建邮件
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
            message.setSubject(subject);

            // 设置邮件内容（文本 or HTML）
            String contentType = isHtml ? "text/html; charset=utf-8" : "text/plain; charset=utf-8";
            message.setContent(body, contentType);

            // 发送邮件
            Transport.send(message);
            System.out.println("✅ 邮件发送成功！");

        } catch (MessagingException e) {
            e.printStackTrace();
            System.err.println("❌ 邮件发送失败：" + e.getMessage());
        }
    }

    public static void main(String[] args) {
        sendEmail(
                "910815206@qq.com",
                "测试邮件",
                "<h1>你好，这是一封来自 Java 的 HTML 邮件！</h1>",
                true  // true = HTML 邮件，false = 纯文本
        );
    }

}
package com.example.PictureAndVideoSharingSystem.Service;

import com.example.PictureAndVideoSharingSystem.Mapper.NoticeMapper;
import com.example.PictureAndVideoSharingSystem.Poji.Notice;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Date;

import static com.example.PictureAndVideoSharingSystem.Util.DateUtil.Time_Difference;
import static com.example.PictureAndVideoSharingSystem.Util.Email.sendEmail;
import static com.example.PictureAndVideoSharingSystem.Util.VerififactionCode.generateVerificationCode;

@Service
public class NoticeService {
    @Resource
    NoticeMapper noticeMapper;

    public Notice getVerifiactionCode(Notice notice, int i) {
        String VerifiactionCode =generateVerificationCode() ;
        //code的值0代表注册，1代表找回密码
        int Code =i;
        String email = notice.getEmail();
        Date time = new Date();
        System.out.println(email);
        try {
            sendEmail(
                    email,  // ✅ 这里应该是变量 email，不是字符串 "email"
                    "【图片影像共享系统】您的验证码",
                    "<h2>您好！</h2>" +
                            "<p>您申请的验证码是：<strong style='color: #007bff; font-size: 1.2em;'>"
                            + VerifiactionCode + "</strong></p>" +
                            "<p>该验证码5分钟内有效，请尽快使用。</p>" +
                            "<p>如非本人操作，请忽略此邮件。</p>",
                    true  // 发送 HTML 邮件
            );
            noticeMapper.addNotice(email,VerifiactionCode,Code,time);
            System.out.println("验证码邮件已发送至: " + email);
        } catch (Exception e) {
            System.err.println("邮件发送失败: " + e.getMessage());
            throw new RuntimeException("邮件发送失败，请检查邮箱地址或邮件服务器配置", e);
        }
        return notice;
    }

    public boolean selectRegister(String email, String inputCode, int code) {
        // 查询5分钟内有效的验证码
        Date time = new Date();
        if (Time_Difference(noticeMapper.selectNoticeByEmailAndCode(email, code).getTime(), time) < 5) {
            String validNotice = noticeMapper.selectNoticeByEmailAndCode(email, code).getVerificationCode();
            if (validNotice == null) {
                System.out.println("无有效验证码");
                return false;
            }

            // 比较验证码
            if (validNotice.equals(inputCode)) {
                // ✅ 验证码正确且有效
                return true;
            } else {
                System.out.println("验证码错误");
                return false;
            }
        }else{
            return false;
        }
    }
}

package com.example.PictureAndVideoSharingSystem.Controller;

import com.example.PictureAndVideoSharingSystem.Poji.Notice;
import com.example.PictureAndVideoSharingSystem.Service.NoticeService;
import com.example.PictureAndVideoSharingSystem.Service.UserService;
import jakarta.annotation.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class NoticeController {

    @Resource
    private NoticeService noticeService;
    @Resource
    private UserService userService;
    //注册验证码
    @PostMapping("GetVerificationCodePasswordForSignup")
    public ResponseEntity<Map<String, String>> GetVerificationCode(@RequestBody Notice notice) {
        Map<String, String> response = new HashMap<>();
        try {
            noticeService.getVerifiactionCode(notice, 0); // 0 表示注册
            response.put("message", "验证码已发送至邮箱，请查收");
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        } catch (RuntimeException e) {
            response.put("error", "验证码发送失败：" + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    //获取修改密码验证码
    @PostMapping("/GetVerificationCodeForPassword")
    public ResponseEntity<Map<String, String>> GetVerificationCodePassword(@RequestBody Notice notice) {
        Map<String, String> response = new HashMap<>();
        String email = notice.getEmail();
        if(userService.checkemail(email)==1){
            try {
                noticeService.getVerifiactionCode(notice, 1); // 1 表示忘记密码
                response.put("message", "验证码已发送至邮箱，请查收");
                return ResponseEntity.ok(response);
            } catch (IllegalArgumentException e) {
                response.put("error", e.getMessage());
                return ResponseEntity.badRequest().body(response);
            } catch (RuntimeException e) {
                response.put("error", "验证码发送失败：" + e.getMessage());
                return ResponseEntity.status(500).body(response);
            }
        }else{
            response.put("error", "该邮箱还未进行注册");
            return ResponseEntity.status(500).body(response);
        }
    }

}
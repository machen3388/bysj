package com.example.PictureAndVideoSharingSystem.Controller;


import com.example.PictureAndVideoSharingSystem.Poji.User;
import com.example.PictureAndVideoSharingSystem.Service.NoticeService;
import com.example.PictureAndVideoSharingSystem.Service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.coyote.Request;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static com.fasterxml.jackson.databind.type.LogicalType.Map;
import static net.sf.jsqlparser.util.validation.metadata.NamedObject.user;

@RestController
public class UserController {
    @Resource
    private  UserService  userService;
    @Resource
    private NoticeService noticeService;

    //注册
    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody Map<String, String> request) {
        Map<String, String> response = new HashMap<>();
        String email = request.get("email");
        String code = request.get("code");
        String password = request.get("password");

        if (email == null || code == null || password == null) {
            response.put("error", "参数缺失");
            return ResponseEntity.badRequest().body(response);
        }

        try {
            if (noticeService.selectRegister(email, code, 0)) {
                int success = userService.AddUser(email, password);
                if (success > 0 ) {
                    response.put("message", "注册成功！");
                    return ResponseEntity.ok(response);
                } else {
                    response.put("error", "邮箱已存在");
                    return ResponseEntity.badRequest().body(response);
                }
            } else {
                response.put("error", "验证码错误或已过期");
                return ResponseEntity.badRequest().body(response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.put("error", "系统错误：" + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }


    //登录
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user, HttpServletRequest request) {
        String email = user.getEmail();
        String password = user.getPassword();

        Integer result = userService.checkemailAndPassword(email, password);

        if (result == 1) {
            HttpSession session = request.getSession();
            // 存储用户信息到 Session
            session.setAttribute("email", email);
            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, "JSESSIONID=" + session.getId())
                    .body(Collections.singletonMap("message", "登录成功"));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Collections.singletonMap("error", "用户名或密码错误"));
        }
    }

    //登出
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletResponse response) {
        // 销毁 Session 或 Token
        response.setHeader("Set-Cookie", "JSESSIONID=; Max-Age=0; Path=/");
        return ResponseEntity.ok().build();
    }

    //获取sssion
    @GetMapping("/check-session")
    public ResponseEntity<?> checkSession(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("email") != null) {
            String email = (String) session.getAttribute("email"); // ✅ 正确获取 String 类型
            return ResponseEntity.ok(
                    java.util.Map.of(
                            "isValid", true,
                            "email", email
                    )
            );
        } else {
            return ResponseEntity.ok(Collections.singletonMap("isValid", false));
        }
    }

    //获取信息
    @PostMapping("/getUserInfo")
    public ResponseEntity<User> getUserInfo(@RequestBody User user) {
        String email = user.getEmail();
        try {
            User users = userService.userinfo(email);
            if (users != null) {
                return ResponseEntity.ok(users); // ✅ 正确：返回 User 对象
            } else {
                return ResponseEntity.status(404).body(null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(null);
        }
    }

    //通过验证码修改密码
    @PostMapping("/ChangePasswordByVerififcation")
    public ResponseEntity<Map<String, String>> ChangePasswordByVerififcation(@RequestBody Map<String, String> request) {
        Map<String, String> response = new HashMap<>();
        String email = request.get("email");
        String code = request.get("code");
        String password = request.get("password");
        if (email == null || code == null || password == null) {
            response.put("error", "参数缺失");
            return ResponseEntity.badRequest().body(response);
        }
        try {
            if (noticeService.selectRegister(email, code, 1)) {
                int success = userService.updatepassword(email, password);
                if (success > 0) {
                    response.put("message", "注册成功！");
                    return ResponseEntity.ok(response);
                } else {
                    response.put("error", "邮箱已存在");
                    return ResponseEntity.badRequest().body(response);
                }
            } else {
                response.put("error", "验证码错误或已过期");
                return ResponseEntity.badRequest().body(response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.put("error", "系统错误：" + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    //通过旧密码修改密码
    @PostMapping("/ChangePasswordByOldpassword")
    public ResponseEntity<Map<String, String>> ChangePasswordByOldpassword(@RequestBody Map<String, String> request){
        Map<String, String> response = new HashMap<>();
        String email = request.get("email");
        String OldPassword =request.get("OldPassword");
        String NewPassword =request.get("NewPassword");
        if (email == null || OldPassword == null || NewPassword == null) {
            response.put("error", "参数缺失");
            return ResponseEntity.badRequest().body(response);
        }
        try {
            if (userService.ChangPassword(email,OldPassword,NewPassword)>0){
                response.put("message", "修改成功！");
                return ResponseEntity.ok(response);
            }else{
                response.put("error", "密码错误");
                return ResponseEntity.badRequest().body(response);
            }
        }catch (Exception e) {
            e.printStackTrace();
            response.put("error", "系统错误" + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }


    @PostMapping("/UpdateUserinfo")
    public ResponseEntity<Map<String, String>> UpdateUserinfo(@RequestBody Map<String, String> request) {
        Map<String, String> response = new HashMap<>();

        // 从请求中提取参数并处理空值
        String email = request.get("email");
        String nickname = request.get("nickname");
        String contact = request.get("contact");
        String sex = request.get("sex");
        String ageStr = request.get("age");

        int age = 0;
        if (ageStr != null && !ageStr.isEmpty()) {
            try {
                age = Integer.parseInt(ageStr);
            } catch (NumberFormatException e) {
                response.put("error", "年龄必须为数字");
                return ResponseEntity.badRequest().body(response);
            }
        }

        // 检查是否至少有一个字段被修改
        if (email == null && nickname == null && contact == null && sex == null && age <= 0) {
            response.put("error", "至少填写一个字段");
            return ResponseEntity.badRequest().body(response);
        }

        try {
            int result = userService.UpdateUserinfo(email, nickname, contact, sex, age);
            if (result > 0) {
                response.put("message", "修改信息成功");
                return ResponseEntity.ok().body(response);
            } else {
                response.put("error", "修改失败");
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.put("error", "系统错误: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}






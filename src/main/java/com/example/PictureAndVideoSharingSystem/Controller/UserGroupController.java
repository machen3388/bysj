package com.example.PictureAndVideoSharingSystem.Controller;


import com.example.PictureAndVideoSharingSystem.Poji.UserGroup;
import com.example.PictureAndVideoSharingSystem.Service.UserGroupService;
import com.example.PictureAndVideoSharingSystem.Service.UserService;
import jakarta.annotation.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class UserGroupController {
    @Resource
    private UserGroupService userGroupService;

    @PostMapping("/addUserGroup")
    public ResponseEntity<Map<String, String>> addUserGroup(@RequestBody Map<String, String> request){
        Map<String, String> response = new HashMap<>();
        String email = request.get("email");
        String groupName = request.get("groupName");

        if(email == null || groupName == null){
            response.put("参数缺失","error");
            return ResponseEntity.badRequest().body(response);
        }

        try {
            if (userGroupService.addGroup(email,groupName)==1){
                response.put("message", "创建成功");
                return ResponseEntity.ok(response);
            }else {
                response.put("创建失败","error");
                return ResponseEntity.badRequest().body(response);
            }
        }catch (Exception e){
            response.put("系统错误","error");
            return ResponseEntity.status(500).body(response);
        }
    }

    @PostMapping("/SelectUserGroupBybNnmber")
    public ResponseEntity<?> SelectUserGroupBybNnmber(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();

        // 1. 参数校验
        String email = request.get("email");
        if (email == null || email.trim().isEmpty()) {
            response.put("status", "error");
            response.put("message", "参数缺失: email");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        try {
            // 2. 调用 Service 获取用户分组信息
            List<UserGroup> groups = userGroupService.SelectUserGroupBybNnmber(email);

            // 3. 构建响应
            response.put("status", "success");
            if (groups.isEmpty()) {
                response.put("message", "未找到任何分组");
            } else {
                response.put("message", "分组信息获取成功");
            }
            response.put("data", groups);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            // 4. 异常处理
            response.put("status", "error");
            response.put("message", "服务器内部错误: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/UpdateUserGroupNameBynumber")
    public ResponseEntity<Map<String, String>> UpdateUserGroupName(@RequestBody Map<String, String> request){
        Map<String, String> response = new HashMap<>();
        int gnumber = Integer.parseInt(request.get("gnumber"));
        String groupName = request.get("groupName");

        if(gnumber == 0 || groupName == null){
            response.put("status", "error");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        try {
            if (userGroupService.UpdateUserGroupNameBynumber(gnumber,groupName)==1){
                response.put("message", "修改成功");
                return ResponseEntity.ok(response);
            } else {
                response.put("message", "修改失败");
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }
        }catch (Exception e){
            response.put("status", "error");
            response.put("message", "系统内部问题：" + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @PostMapping("/UpdateStatus")
    public ResponseEntity<Map<String,String>> UpdateStatus(@RequestBody Map<String,String> request){
        Map<String, String> response = new HashMap<>();
        String gnumber = request.get("gnumber");
        if(gnumber == null){
            response.put("status", "error");
            response.put("message", "参数缺失: 组别ID");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        try {
            if (userGroupService.UpdateStatus(Integer.parseInt(gnumber))==1){
                response.put("message", "删除成功");
                return ResponseEntity.ok(response);
            }else {
                response.put("message", "删除失败");
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }
        }catch (Exception e){
            response.put("status", "error");
            response.put("message", "系统有误: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}

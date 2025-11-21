package com.example.PictureAndVideoSharingSystem.Controller;

import com.example.PictureAndVideoSharingSystem.Poji.GroupCount;
import com.example.PictureAndVideoSharingSystem.Poji.Notice;
import com.example.PictureAndVideoSharingSystem.Poji.UserGroup;
import com.example.PictureAndVideoSharingSystem.Service.GroupCountService;
import com.example.PictureAndVideoSharingSystem.Service.UserService;
import jakarta.annotation.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class GroupCountController {
    @Resource
    private GroupCountService groupCountService;
    @Resource
    private UserService userService;

    @PostMapping("/JoinUserGroup")
    public ResponseEntity<Map<String, String>> JoinUserGroup(@RequestBody Map<String, String> request) {
        Map<String, String> response = new HashMap<>();
        String email = request.get("email");
        String inviteCode = request.get("inviteCode"); // 修正参数名

        // 检查参数是否缺失
        if (email == null || inviteCode == null) {
            response.put("message", "参数缺失（邮箱或邀请码）");
            return ResponseEntity.badRequest().body(response);
        }

        // 检查是否是组主
        if (groupCountService.VerifyGroupOwner(email, inviteCode) == 1) {
            response.put("message", "这是您创建的组别");
            return ResponseEntity.ok(response);
        }

        // 检查是否已加入
        if (groupCountService.SelectNumber(email, inviteCode) != null) {
            response.put("message", "您已加入该组别");
            return ResponseEntity.ok(response);
        }

        //执行加入操作
        try {
            if (groupCountService.JoinUserGroup(email, inviteCode,1) == 1) {
                response.put("message", "加入成功");
                return ResponseEntity.ok(response);
            } else {
                response.put("message", "加入失败（邀请码无效或组已满）");
                return ResponseEntity.badRequest().body(response);
            }
        } catch (Exception e) {
            response.put("message", "系统错误: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @PostMapping("/getGroupCountNumber")
    public ResponseEntity<?> getGroupCountNumber(@RequestBody Map<String, String> request) {
        // 1. 验证参数
        String gnumberStr = request.get("gnumber");
        if (gnumberStr == null || gnumberStr.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "参数缺失: gnumber"));
        }

        int gnumber;
        try {
            gnumber = Integer.parseInt(gnumberStr);
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body(Map.of("message", "gnumber 格式错误: " + gnumberStr));
        }

        try {
            // 2. 调用 Service 获取待审核用户列表
            List<Map<String, Object>> pendingUsers = groupCountService.getPendingUsersEmails(gnumber);

            // 3. 处理结果
            if (pendingUsers.isEmpty()) {
                return ResponseEntity.ok(Map.of("message", "没有待审核用户"));
            }
            return ResponseEntity.ok(pendingUsers); // 直接返回 List 而不是 Map

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(
                    Map.of("message", "服务器错误: " + e.getMessage())
            );
        }
    }

    @PostMapping("/AgreeGroupApply")
    public ResponseEntity<Map<String, String>> AgreeGroupApply(@RequestBody Map<String, String> request){
         Map<String, String> response = new HashMap<>();
         String numberStr = request.get("number");
         String gnumberStr = request.get("gnumber");
         if(numberStr.isEmpty() || gnumberStr.isEmpty()){
             response.put("message", "参数缺失");
             return ResponseEntity.badRequest().body(response);
         }
         Long number=Long.parseLong(numberStr);
         Integer gnumber = Integer.parseInt(gnumberStr);
         try {
             if (groupCountService.updatestateGroupCount(number,gnumber,1)>0){
                 response.put("message", "同意成功");
                 return ResponseEntity.ok(response);
             }else {
                 response.put("message", "同意失败");
                 return ResponseEntity.badRequest().body(response);
             }
         }catch (Exception e){
             response.put("message", "服务器错误");
             return ResponseEntity.internalServerError().body(response);
         }
    }

    @PostMapping("/RejectGroupApply")
    public ResponseEntity<Map<String, String>> RejectGroupApply(@RequestBody Map<String, String> request){
        Map<String, String> response = new HashMap<>();
        String numberStr = request.get("number");
        String gnumberStr = request.get("gnumber");
        if(numberStr.isEmpty() || gnumberStr.isEmpty()){
            response.put("message", "参数缺失");
            return ResponseEntity.badRequest().body(response);
        }
        Long number=Long.parseLong(numberStr);
        Integer gnumber = Integer.parseInt(gnumberStr);
        try {
            if (groupCountService.updatestateGroupCount(number,gnumber,-1)>0){
                response.put("message", "同意成功");
                return ResponseEntity.ok(response);
            }else {
                response.put("message", "同意失败");
                return ResponseEntity.badRequest().body(response);
            }
        }catch (Exception e){
            response.put("message", "服务器错误");
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @PostMapping("/getGroupMembers")
    public ResponseEntity<?> getGroupMembers(@RequestBody Map<String, String> request) {
        // 1. 验证参数
        String gnumberStr = request.get("gnumber");
        if (gnumberStr == null || gnumberStr.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "参数缺失: gnumber"));
        }

        int gnumber;
        try {
            gnumber = Integer.parseInt(gnumberStr);
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body(Map.of("message", "gnumber 格式错误: " + gnumberStr));
        }

        try {
            // 2. 调用 Service 获取待审核用户列表
            List<Map<String, Object>> pendingUsers = groupCountService.getGroupMembers(gnumber);

            // 3. 处理结果
            if (pendingUsers.isEmpty()) {
                return ResponseEntity.ok(Map.of("message", "该分组没有用户"));
            }
            return ResponseEntity.ok(pendingUsers); // 直接返回 List 而不是 Map

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(
                    Map.of("message", "服务器错误: " + e.getMessage())
            );
        }
    }

    //设置为管理员
    @PostMapping("/setAdmin")
    @Transactional
    public ResponseEntity<Map<String, String>> setAdmin(@RequestBody Map<String, Object> request) {
        Map<String, String> response = new HashMap<>();

        Object gnumberObj = request.get("gnumber");
        if (gnumberObj == null) {
            response.put("message", "参数 gnumber 为 null");
            return ResponseEntity.badRequest().body(response);
        }
        String gnumberStr = gnumberObj.toString(); // 关键修复：不再强制转换

        Object numberObj = request.get("number");
        if (numberObj == null) {
            response.put("message", "参数 number 为 null");
            return ResponseEntity.badRequest().body(response);
        }

        List<String> numberStrList = new ArrayList<>();
        if (numberObj instanceof List<?> list) {
            for (Object item : list) {
                numberStrList.add(item.toString());
            }
        } else {
            numberStrList.add(numberObj.toString());
        }

        // 参数验证（gnumberStr 为空检查）
        if (gnumberStr.isEmpty() || numberStrList.isEmpty()) {
            response.put("message", "参数缺失");
            return ResponseEntity.badRequest().body(response);
        }

        try {
            Integer gnumber = Integer.parseInt(gnumberStr);
            int successCount = 0;

            for (String numberStr : numberStrList) {
                Long number = Long.parseLong(numberStr);

                if (groupCountService.getPermissionGroupCount(number, gnumber) == 2) {
                    response.put("message", "存在已是管理员的成员: " + number);
                    return ResponseEntity.ok(response);
                }

                int updateCount = groupCountService.updatepermissionGroupCount(number, gnumber, 2);
                if (updateCount <= 0) {
                    throw new RuntimeException("更新失败: number=" + number + ", gnumber=" + gnumber);
                }
                successCount++;
            }

            response.put("message", "成功设置 " + successCount + " 个成员为管理员");
            return ResponseEntity.ok(response);

        } catch (NumberFormatException e) {
            response.put("message", "参数格式错误: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            response.put("message", "系统错误: " + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    //移除管理员
    @PostMapping("/setDisAdmin")
    @Transactional
    public ResponseEntity<Map<String, String>> setDisAdmin(@RequestBody Map<String, Object> request) {
        Map<String, String> response = new HashMap<>();

        Object gnumberObj = request.get("gnumber");
        if (gnumberObj == null) {
            response.put("message", "参数 gnumber 为 null");
            return ResponseEntity.badRequest().body(response);
        }
        String gnumberStr = gnumberObj.toString();

        Object numberObj = request.get("number");
        if (numberObj == null) {
            response.put("message", "参数 number 为 null");
            return ResponseEntity.badRequest().body(response);
        }

        List<String> numberStrList = new ArrayList<>();
        if (numberObj instanceof List<?> list) {
            for (Object item : list) {
                numberStrList.add(item.toString());
            }
        } else {
            numberStrList.add(numberObj.toString());
        }

        if (gnumberStr.isEmpty() || numberStrList.isEmpty()) {
            response.put("message", "参数缺失");
            return ResponseEntity.badRequest().body(response);
        }

        try {
            Integer gnumber = Integer.parseInt(gnumberStr);
            int successCount = 0;

            for (String numberStr : numberStrList) {
                Long number = Long.parseLong(numberStr);

                if (groupCountService.getPermissionGroupCount(number, gnumber) != 2) {
                    response.put("message", "成员 " + number + " 不是管理员，无法取消");
                    return ResponseEntity.ok(response);
                }

                int updateCount = groupCountService.updatepermissionGroupCount(number, gnumber, 1);
                if (updateCount <= 0) {
                    throw new RuntimeException("更新失败: number=" + number + ", gnumber=" + gnumber);
                }
                successCount++;
            }

            response.put("message", "成功取消 " + successCount + " 个成员的管理员权限");
            return ResponseEntity.ok(response);

        } catch (NumberFormatException e) {
            response.put("message", "参数格式错误: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            response.put("message", "系统错误: " + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }


    //删除成员
    @PostMapping("/removeMember")
    @Transactional
    public ResponseEntity<Map<String, String>> removeMember(@RequestBody Map<String, Object> request) {
        Map<String, String> response = new HashMap<>();

        Object gnumberObj = request.get("gnumber");
        if (gnumberObj == null) {
            response.put("message", "参数 gnumber 为 null");
            return ResponseEntity.badRequest().body(response);
        }
        String gnumberStr = gnumberObj.toString(); // 关键修复：不再强制转换

        Object numberObj = request.get("number");
        if (numberObj == null) {
            response.put("message", "参数 number 为 null");
            return ResponseEntity.badRequest().body(response);
        }

        List<String> numberStrList = new ArrayList<>();
        if (numberObj instanceof List<?> list) {
            for (Object item : list) {
                numberStrList.add(item.toString());
            }
        } else {
            numberStrList.add(numberObj.toString());
        }

        if (gnumberStr.isEmpty() || numberStrList.isEmpty()) {
            response.put("message", "参数缺失");
            return ResponseEntity.badRequest().body(response);
        }

        try {
            Integer gnumber = Integer.parseInt(gnumberStr);
            int successCount = 0;

            for (String numberStr : numberStrList) {
                Long number = Long.parseLong(numberStr);

                int updateCount = groupCountService.updatestateGroupCount(number, gnumber, -2);
                if (updateCount <= 0) {
                    throw new RuntimeException("移除失败: number=" + number + ", gnumber=" + gnumber);
                }
                successCount++;
            }

            response.put("message", "成功移除 " + successCount + " 个成员");
            return ResponseEntity.ok(response);

        } catch (NumberFormatException e) {
            response.put("message", "参数格式错误: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        } catch (Exception e) {
            response.put("message", "系统错误: " + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }
}
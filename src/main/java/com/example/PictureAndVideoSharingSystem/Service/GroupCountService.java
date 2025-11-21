package com.example.PictureAndVideoSharingSystem.Service;

import com.example.PictureAndVideoSharingSystem.Mapper.GroupCountMapper;
import com.example.PictureAndVideoSharingSystem.Mapper.UserGroupMapper;
import com.example.PictureAndVideoSharingSystem.Mapper.UserMapper;
import com.example.PictureAndVideoSharingSystem.Poji.GroupCount;
import com.example.PictureAndVideoSharingSystem.Poji.User;
import com.example.PictureAndVideoSharingSystem.Poji.UserGroup;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class GroupCountService {
    @Resource
    private GroupCountMapper groupCountMapper;
    @Resource
    private UserMapper userMapper;
    @Resource
    private UserGroupMapper userGroupMapper;

    // 验证组主
    public Integer VerifyGroupOwner(String email, String inviteCode) {
        long currentUserNumber = userMapper.getNumber(email);
        UserGroup groupOwner = userGroupMapper.selectNumberByInvitation(inviteCode);

        if (groupOwner == null) return 0;

        long ownerNumber = groupOwner.getNumber();
        return (currentUserNumber == ownerNumber) ? 1 : 0;
    }

    //检查是否已加入
    public Integer SelectNumber(String email, String inviteCode) {
        long currentUserNumber = userMapper.getNumber(email);
        UserGroup userGroup = userGroupMapper.selectGnumberByInvitation(inviteCode);

        if (userGroup == null) return null;

        int gnumber = userGroup.getGnumber();
        return groupCountMapper.getGroupCountByNumberandGnumber(currentUserNumber, gnumber) != null ? null: 1;
    }

    // 加入分组（
    public Integer JoinUserGroup(String email, String inviteCode,int permission) {
        long number = userMapper.getNumber(email);
        UserGroup userGroup = userGroupMapper.selectGnumberByInvitation(inviteCode);

        if (userGroup == null) {
            return 0;
        }

        int gnumber = userGroup.getGnumber();

        int result = groupCountMapper.addGroupCount(number, gnumber, permission, 0);
        return (result > 0) ? 1 : 0;
    }

    public List<Map<String, Object>> getPendingUsersEmails(int gnumber) {
        List<GroupCount> pendingUsers = groupCountMapper.getInformationByGnumber(gnumber);
        List<Map<String, Object>> result = new ArrayList<>();

        for (GroupCount user : pendingUsers) {
            long number = user.getNumber();
            String email = userMapper.getEmail(number);

            Map<String, Object> userData = new HashMap<>();
            userData.put("number", number);
            userData.put("email", email);
            result.add(userData);
        }
        return result;
    }

    public Integer updatestateGroupCount(long number, int gnumber,int state) {
        if (groupCountMapper.updatestateGroupCount(number,gnumber,state) > 0) {
            return 1;
        }else {
            return 0;
        }
    }

    public List<Map<String, Object>> getGroupMembers (int gnumber){
        List<GroupCount> pendingUsers = groupCountMapper.getGroupMembers(gnumber);
        List<Map<String, Object>> result = new ArrayList<>();

        for (GroupCount user : pendingUsers) {
            long number = user.getNumber();
            int permission = user.getPermission();
            String email = userMapper.getEmail(number);
            Map<String, Object> userData = new HashMap<>();
            userData.put("number", number);
            userData.put("email", email);
            userData.put("permission", permission);
            result.add(userData);
        }
        return result;
    }

    public Integer updatepermissionGroupCount(long number,int gnumber,int permission){
        return groupCountMapper.updatepermissionGroupCount(number,gnumber,permission);
    }

    public Integer getPermissionGroupCount(long number,int gnumber){
        return groupCountMapper.getPermissionGroupCount(number,gnumber);
    }

}
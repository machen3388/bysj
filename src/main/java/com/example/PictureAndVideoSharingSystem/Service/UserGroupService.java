package com.example.PictureAndVideoSharingSystem.Service;

import com.example.PictureAndVideoSharingSystem.Mapper.GroupCountMapper;
import com.example.PictureAndVideoSharingSystem.Mapper.UserGroupMapper;
import com.example.PictureAndVideoSharingSystem.Mapper.UserMapper;
import com.example.PictureAndVideoSharingSystem.Poji.UserGroup;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.PictureAndVideoSharingSystem.Util.VerififactionCode.generateVerificationCode;

@Service
public class UserGroupService {
    @Resource
    private UserGroupMapper userGroupMapper;
    @Resource
    private UserMapper userMapper;
    @Resource
    GroupCountMapper groupCountMapper;

    //创建分组
    public Integer addGroup(String email,String gName) {
        String invitation =generateVerificationCode() ;
        System.out.println(invitation);
        //邀请码唯一
        while(userGroupMapper.selectInvitationByInvitation(invitation) != 0){
            invitation =generateVerificationCode() ;
        }
        long number = userMapper.getNumber(email);
        System.out.println(number);
        if(userGroupMapper.selectInvitationByInvitation(invitation) == 0){
            userGroupMapper.AddGroup(number,gName,invitation);
            return 1;
        }
        else return 0;
    }

    public List<UserGroup> SelectUserGroupBybNnmber(String email){
        long number = userMapper.getNumber(email);
        return userGroupMapper.selectGroupByNumber(number);
    }

    public Integer UpdateUserGroupNameBynumber(int gnumber,String name){
        int result=userGroupMapper.updateNameGroup(gnumber,name);
        if(result==1){
            return 1;
        }else {
            return 0;
        }
    }

    public Integer UpdateStatus(int gnumber) {
        int result = userGroupMapper.updatestatus(gnumber);
        if(result==1){
            return 1;
        }else {
            return 0;
        }
    }
}
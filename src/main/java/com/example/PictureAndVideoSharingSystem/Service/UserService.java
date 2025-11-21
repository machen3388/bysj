package com.example.PictureAndVideoSharingSystem.Service;

import com.example.PictureAndVideoSharingSystem.Mapper.UserMapper;
import com.example.PictureAndVideoSharingSystem.Poji.Notice;
import com.example.PictureAndVideoSharingSystem.Poji.User;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

@Service

public class UserService {
    @Resource
    UserMapper userMapper;
    //注册
    public int AddUser(String email , String password) {
        if (userMapper.checkemail(email) == 0) {
            return userMapper.adduser(email, password);
        }else
        {
            return 0;
        }
    }

    public  Integer checkemail(String email) {
        return userMapper.checkemail(email);
    }

    public int updatepassword(String email, String password){
        return userMapper.updatepassword(email,password);
    }
    public Integer checkemailAndPassword(String email, String password) {
        if (userMapper.checkEmailAndPassword(email,password) == 1) {
            return 1;
        }else {
            return 0;
        }
    }

    public User userinfo(String email){
        return userMapper.getuserinfo(email);
    }

    public Integer ChangPassword(String email, String OldPassword, String NewPassword) {
        if (userMapper.checkEmailAndPassword(email,OldPassword) == 1) {
            int result = userMapper.updatepassword(email,NewPassword);
            return result;
        }else
            return 0;
    }

    public int UpdateUserinfo(String email,String nickname,String contact, String sex,int age){
        if (userMapper.updateUserinfo(email, nickname, contact, sex, age)>0){
            return 1;
        }else
        return 0;
    }
}


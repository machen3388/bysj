package com.example.PictureAndVideoSharingSystem.Mapper;

import com.example.PictureAndVideoSharingSystem.Poji.Notice;
import org.apache.ibatis.annotations.*;
import java.util.Date;

@Mapper
public interface NoticeMapper {
    //注册和找回密码
    @Insert("INSERT INTO notice (email, VerificationCode, code, time) " +
            "VALUES (#{email}, #{verificationCode}, #{code}, #{time})")
    void addNotice(
            @Param("email") String email,
            @Param("verificationCode") String verificationCode,
            @Param("code") int code,
            @Param("time") Date time
    );

    //查询验证码和时间
    @Select("SELECT * FROM notice WHERE email = #{email}  AND code = #{code} ORDER BY time DESC LIMIT 1")
    Notice selectNoticeByEmailAndCode(
            @Param("email") String email,
            @Param("code") int code
    );

}
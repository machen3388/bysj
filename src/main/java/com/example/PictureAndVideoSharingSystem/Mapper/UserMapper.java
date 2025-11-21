package com.example.PictureAndVideoSharingSystem.Mapper;


import com.example.PictureAndVideoSharingSystem.Poji.User;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {
    //注册
    @Insert("insert into `user` (email,password) values (#{email}, #{password} )")
    int adduser(
            @Param("email")String email,
            @Param("password")String password
    );

    //查询这个账号是否已注册
    @Select("select COUNT(*) from `user` where email = #{ email}")
    Integer checkemail(
            @Param("email")String email
    );

    //修改密码
    @Update("UPDATE `user` SET password = #{password} WHERE email = #{email};")
    int updatepassword(
            @Param("email")String email,
            @Param("password")String password
    );

    //查询账号密码
    @Select("select COUNT(*) from `user` where email=#{email} and password= #{password}")
    Integer checkEmailAndPassword(
            @Param("email") String email,
            @Param("password")String password
    );

    //查询信息
    @Select("Select nickname,age,sex,number,contact from `user` where email= #{email}")
    User getuserinfo(
            @Param("email") String  email
    );

    @Select("SELECT number from user where email =#{email}")
    long getNumber(
            @Param("email")String  email
    );

    @Select("SELECT email  from user where number =#{number}")
    String getEmail(
            @Param("number")long  number
    );



    //更新个人信息
    @Update("UPDATE `user` set Nickname=#{nickname},contact=#{contact},sex=#{sex},age=#{age} where email=#{email}")
    int updateUserinfo(
            @Param("email")String email,
            @Param("nickname")String nickname,
            @Param("contact")String contact,
            @Param("sex")String sex,
            @Param("age")int age
    );

}

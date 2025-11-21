package com.example.PictureAndVideoSharingSystem.Mapper;

import com.example.PictureAndVideoSharingSystem.Poji.Admin;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AdminMapper {

    @Select("SELECT * FROM admin WHERE number=#{number} AND password=#{password}")
    Admin selectByNumberAndPassword(
            @Param("number") String number,
            @Param("password") String password
    );

    @Insert("INSERT INTO admin (number, password) VALUES (#{number}, #{password})")
    void AddAdmin(
            @Param("number") String number,
            @Param("password") String password
    );
}
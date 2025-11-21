package com.example.PictureAndVideoSharingSystem.Mapper;

import com.example.PictureAndVideoSharingSystem.Poji.GroupCount;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface GroupCountMapper {

    // 用户注册
    @Insert("INSERT INTO groupcount ( number, gnumber, permission, state) " +
            "VALUES ( #{number}, #{gnumber}, #{permission}, #{state})")
    Integer addGroupCount(
            @Param("number") long number,
            @Param("gnumber") int gnumber,
            @Param("permission") int permission,
            @Param("state") int state
    );

    // 修改权限
    @Update("UPDATE groupcount SET permission = #{permission} WHERE number = #{number} And gnumber=#{gnumber}")
    Integer updatepermissionGroupCount(
            @Param("number") long number,
            @Param("gnumber")int gnumber,
            @Param("permission") int permission
    );

    // 同意和拒绝
    @Update("UPDATE groupcount SET state = #{state} WHERE number = #{number} And gnumber=#{gnumber}")
    Integer updatestateGroupCount(
            @Param("number") long number,
            @Param("gnumber") int gnumber,
            @Param("state") int state

    );

    //查询权限
    @Select("select permission from groupcount where number=#{number} and gnumber=#{gnumber} ")
    Integer getPermissionGroupCount(
            @Param("number")long number,
            @Param("gnumber")int gnumber
    );

    // 查询分组内人员信息（只查 number）
    @Select("SELECT number FROM groupcount WHERE gnumber = #{gnumber} AND state = 1")
    GroupCount getGroupNumberByGnumber(
            @Param("gnumber") int gnumber
    );

    //查询是否加入
    @Select("select COUNT(*) from groupcount where number=#{number} AND gnumber = #{gnumber} AND (state = 1 or state 0)")
    GroupCount getGroupCountByNumberandGnumber(
            @Param("number") long number,
            @Param("gnumber") int gnumber
    );

    //进组申请查询
    @Select("select number from groupcount where gnumber = #{gnumber} AND state = 0")
    List<GroupCount> getInformationByGnumber(
            @Param("gnumber") int gnumber
    );

    @Select("select number,permission from groupcount where gnumber=#{gnumber} and state=1")
    List<GroupCount> getGroupMembers(
            @Param("gnumber")int gnumber
    );
}
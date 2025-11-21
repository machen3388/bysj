package com.example.PictureAndVideoSharingSystem.Mapper;

import com.example.PictureAndVideoSharingSystem.Poji.UserGroup;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserGroupMapper {

    // 注册分组
    @Insert("INSERT INTO usergroup (number, gname, invitation,status) VALUES (#{number}, #{gname}, #{invitation},1)")
    int AddGroup(
            @Param("number") long number,
            @Param("gname") String gname,
            @Param("invitation") String invitation
    );

    // 修改分组名称
    @Update("UPDATE usergroup SET gname = #{gname} WHERE gnumber = #{gnumber}")
    Integer updateNameGroup(
            @Param("gnumber") int gnumber,
            @Param("gname") String gname
    );

    @Update("UPDATE usergroup SET status=0  WHERE gnumber = #{gnumber}")
    Integer updatestatus(
            @Param("gnumber") int gnumber
    );

    // 查询账号下分组
    @Select("SELECT * FROM usergroup WHERE number = #{number} and status=1")
    List<UserGroup> selectGroupByNumber(
            @Param("number") long number
    );

    //查询验证码
    @Select("select count(*) from usergroup where invitation=#{invitation}")
    Integer selectInvitationByInvitation(
            @Param("invitation")String invitation
    );

    //通过验证码查询组号
    @Select("SELECT gnumber from usergroup where invitation=#{invitation}")
    UserGroup selectGnumberByInvitation(
            @Param("invitation")String invitation
    );

    //通过验证码查询组号
    @Select("SELECT number from usergroup where invitation=#{invitation}")
    UserGroup selectNumberByInvitation(
            @Param("invitation")String invitation
    );
    

}
package com.le.source_code_springboot_project.mapper;

import com.le.source_code_springboot_project.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author 程序员阿乐
 * @version 1.0
 * @date 2025-08-07
 * @description
 */
@Mapper
public interface UserMapper {

    @Select("select * from user")
    public List<User> getAllUser();

    @Insert("insert into user(userAccount,userPassword) values(#{userAccount},#{userPassword})")
    public Integer insertUser(User user);

    public User getUserById(Long id);
}

package com.example.demo.mapper;// 定义 Mapper 接口，负责与数据库交互

import com.example.demo.entity.Student;// 导入 Student 实体类
import org.apache.ibatis.annotations.*;// MyBatis 的注解，用于定义 SQL 语句
import java.util.List;// 这个接口定义了对 student 表的 CRUD 操作

@Mapper // 这个注解告诉 Spring 这是一个 MyBatis 的 Mapper 接口
public interface StudentMapper {
    // 查找所有学生记录
    @Select("SELECT * FROM student")// 这个 SQL 语句会返回 student 表中的所有记录，并自动映射到 List<Student> 中
    List<Student> findAll();
    // 根据 id 查找学生记录
    @Select("SELECT * FROM student WHERE id = #{id}")// 这个 SQL 语句会自动将方法参数 id 映射到 SQL 中
    Student findById(Integer id);
    // 插入学生记录
    @Insert("INSERT INTO student(name, age) VALUES(#{name}, #{age})")// 这个 SQL 语句会自动将 student 对象的 name 和 age 属性映射到 SQL 中
    @Options(useGeneratedKeys = true, keyProperty = "id") // 让 MyBatis 获取自增主键
    void insert(Student student);
    // 更新学生记录
    @Update("UPDATE student SET name = #{name}, age = #{age} WHERE id = #{id}")// 这个 SQL 语句会自动将 student 对象的 name、age 和 id 属性映射到 SQL 中
    void update(Student student);
    // 删除学生记录
    @Delete("DELETE FROM student WHERE id = #{id}")// 这个 SQL 语句会自动将方法参数 id 映射到 SQL 中
    void delete(Integer id);
}
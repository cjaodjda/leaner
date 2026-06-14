package com.example.demo.service;// 定义 StudentService 接口，提供对学生数据的业务逻辑操作，这个接口会被 StudentServiceImpl 实现

import com.example.demo.entity.Student;// 导入 Student 实体类
import java.util.List;// 定义 StudentService 接口，提供对学生数据的业务逻辑操作，这个接口会被 StudentServiceImpl 实现

// 这个接口定义了对学生数据的业务逻辑操作，具体实现会在 StudentServiceImpl 中完成
public interface StudentService {
    List<Student> findAll();// 查找所有学生记录
    Student findById(Integer id);// 根据 id 查找学生记录
    void insert(Student student);// 插入学生记录
    void update(Student student);// 更新学生记录
    void delete(Integer id);// 删除学生记录
}
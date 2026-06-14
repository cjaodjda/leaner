package com.example.demo.service.impl;

import com.example.demo.entity.Student;// 导入 Student 实体类
import com.example.demo.mapper.StudentMapper;// 导入 StudentMapper 接口
import com.example.demo.service.StudentService;// 导入 StudentService 接口
import org.springframework.beans.factory.annotation.Autowired;// 导入 Spring 的注解，用于自动注入依赖
import org.springframework.stereotype.Service;// 导入 Spring 的注解，标记这是一个 Service
import lombok.RequiredArgsConstructor;// Lombok 的注解，生成构造函数，简化代码
import java.util.List;// 导入 List 接口

@Service // 这个注解告诉 Spring 这是一个 Service 类
@RequiredArgsConstructor // Lombok 的注解，生成构造函数，简化代码
public class StudentServiceImpl implements StudentService {

    private final StudentMapper studentMapper; // 注入 StudentMapper，用于与数据库交互

    @Override
    public List<Student> findAll() {
        return studentMapper.findAll(); // 调用 Mapper 的方法获取所有学生记录
    }

    @Override
    public Student findById(Integer id) {
        return studentMapper.findById(id); // 调用 Mapper 的方法根据 id 获取学生记录
    }

    @Override
    public void insert(Student student) {
        studentMapper.insert(student); // 调用 Mapper 的方法插入学生记录
    }

    @Override
    public void update(Student student) {
        studentMapper.update(student); // 调用 Mapper 的方法更新学生记录
    }

    @Override
    public void delete(Integer id) {
        studentMapper.delete(id); // 调用 Mapper 的方法删除学生记录
    }
}
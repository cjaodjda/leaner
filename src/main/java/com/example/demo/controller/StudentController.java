package com.example.demo.controller;

import com.example.demo.entity.Student;// 导入 Student 实体类
import com.example.demo.service.StudentService;// 导入 StudentService 接口 
import org.springframework.beans.factory.annotation.Autowired;// 导入 Spring 的注解，用于自动注入依赖
import org.springframework.web.bind.annotation.*;// 导入 Spring 的注解，用于定义 RESTful
import lombok.RequiredArgsConstructor;// Lombok 的注解，生成构造函数，简化代码

import java.util.List;// 导入 List 接口

@RestController // 这个注解告诉 Spring 这是一个 RESTful 控制器
@RequestMapping("/students") // 定义请求路径的前缀，所有方法的路径都会以 /students 开头
@RequiredArgsConstructor // Lombok 的注解，生成构造函数，简化代码
public class StudentController {
    
    private final StudentService studentService; // 注入 StudentService，用于处理学生数据的业务逻辑

    @GetMapping // 这个注解定义了一个 GET 请求，路径为 /students
    public List<Student> findAll() {
        return studentService.findAll(); // 调用 Service 的方法获取所有学生记录
    }

    @GetMapping("/{id}") // 这个注解定义了一个 GET 请求，路径为 /students/{id}
    public Student findById(@PathVariable Integer id) { // @PathVariable 注解将 URL 中的 id 映射到方法参数
        return studentService.findById(id); // 调用 Service 的方法根据 id 获取学生记录
    }

    @PostMapping // 这个注解定义了一个 POST 请求，路径为 /students
    public void insert(@RequestBody Student student) { // @RequestBody 注解将请求体中的 JSON 映射到 Student 对象
        studentService.insert(student); // 调用 Service 的方法插入学生记录
    }

    @PutMapping("/{id}") // 这个注解定义了一个 PUT 请求，路径为 /students/{id}
    public void update(@PathVariable Integer id, @RequestBody Student student) { // @PathVariable 和 @RequestBody 注解分别映射 URL 中的 id 和请求体中的 JSON
        student.setId(id); // 设置 student 对象的 id 属性，以便更新时使用
        studentService.update(student); // 调用 Service 的方法更新学生记录
    }

    @DeleteMapping("/{id}") // 这个注解定义了一个 DELETE 请求，路径为 /students/{id}
    public void delete(@PathVariable Integer id) { // @PathVariable 注解将 URL 中的 id 映射到方法参数
        studentService.delete(id); // 调用 Service 的方法删除学生记录
    }
}
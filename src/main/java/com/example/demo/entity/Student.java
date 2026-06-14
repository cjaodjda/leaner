package com.example.demo.entity;// 定义 Student 实体类，映射到数据库中的 student 表

import lombok.Data;// Lombok 的注解，简化代码，自动生成 getter/setter/toString 等方法

@Data  // 这个注解会生成 getter/setter/toString 等
public class Student {
    private Integer id;    // 包装类型，因为数据库 id 自增，新增时 id 为 null
    private String name;
    private Integer age;
}
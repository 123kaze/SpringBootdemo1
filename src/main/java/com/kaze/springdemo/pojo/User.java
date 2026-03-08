package com.kaze.springdemo.pojo;

import jakarta.persistence.*;

//我们希望映射为一个表，那么可以进行加上一个@Table的注解
@Table(name = "tb_user")
@Entity  // 再加上一个实体的注解
public class User {
    @Id  //jakarta 的用于标注关系型数据库，spring的用于非关系型数据库（如MongoDB）
    // jaka的必须配合Entity使用，spring不用
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // 指定自动生成方式，这里是自增
    @Column(name = "user_id")  // 数据库一般蛇形
    private Integer id;
    private String user_name;
    private String password;
    private String email;
    private String phone;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getUsername() {
        return user_name;
    }
    public void setUsername(String username) {
        this.user_name = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
}


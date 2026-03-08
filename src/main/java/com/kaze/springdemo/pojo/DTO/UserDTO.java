package com.kaze.springdemo.pojo.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

public class UserDTO {
    private Integer id;
    @NotNull  // 除了这里之外，还需要再需要验证参数的地方加入一个@validated
    @NotBlank(message = "用户名不能为空")
    private String user_name;
    @NotBlank(message = "密码不能为空")
    @Length(min=6, max=12)
    private String password;
    @Email(message = "email格式不正确")
    private String email;
    private String phone;

    public Integer getId() {
        return id;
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
    @Override
    public String toString() {
        return "UserDTO{"+
                "userName="+user_name+'\'' +
                ",password="+ password + '\'' +
                ",email=" + email + '\''+ '}' ;
    }
}

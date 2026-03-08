package com.kaze.springdemo.controlller;


import com.kaze.springdemo.pojo.DTO.ResponseMessage;
import com.kaze.springdemo.pojo.DTO.UserDTO;
import com.kaze.springdemo.pojo.User;
import com.kaze.springdemo.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController // 接口方法返回对象，转换成json文本
@RequestMapping("/user") // 导航，即local:9000/user/**

public class UserController {
    // 自动装配
    @Autowired
    IUserService userService;
    // 使用rest风格接口，根据客户端不同请求方法
    // 增加
    @PostMapping() // URL: /user/
    // string并不合适
    public ResponseMessage<Object> add(@Validated @RequestBody UserDTO user)   // 用UserDTO来传输，但是这里比较简单，故省略
    { // 这样就完成了统一的参数校验，但是传出去前端的数据类型不统一，所有我们需要一个统一的异常处理
        userService.add(user);
        return ResponseMessage.success();
    }

    // 查询
    @GetMapping("/{id}")  // 用这个表示Get方法的查询
    public ResponseMessage<Object> add(@PathVariable Integer id)   // 用UserDTO来传输，但是这里比较简单，故省略
    { // 这样就完成了统一的参数校验，但是传出去前端的数据类型不统一，所有我们需要一个统一的异常处理
        User userNew = userService.get(id);
        return ResponseMessage.success();
    }
   // 修改
    @PutMapping()
    public ResponseMessage<Object> edit(@Validated @RequestBody UserDTO user)   // 用UserDTO来传输，但是这里比较简单，故省略
    { // 这样就完成了统一的参数校验，但是传出去前端的数据类型不统一，所有我们需要一个统一的异常处理
        userService.edit(user);
        return ResponseMessage.success();
    }
    // 删除用户
    @DeleteMapping("/{id}")
    public  ResponseMessage<Object> delete(@PathVariable Integer id)
    {
        userService.delete(id);
        return ResponseMessage.success();
    }
}

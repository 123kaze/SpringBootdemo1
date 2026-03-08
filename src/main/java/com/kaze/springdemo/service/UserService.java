package com.kaze.springdemo.service;


import com.kaze.springdemo.pojo.DTO.UserDTO;
import com.kaze.springdemo.pojo.User;
import com.kaze.springdemo.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// 创建一个接口，会对以后扩展友好处
@Service  //Service 注解，即Spring的Bean 就是一个Component
public class UserService implements IUserService {

        @Autowired
        UserRepository userRepository;
        @Override
        public User add(UserDTO user)
        {
            User userPojo = new User();
            // 用BeanUtils拷贝一份数据，然后进行数据转化之后操作
            BeanUtils.copyProperties(user,userPojo);
            // 调用数据访问类
            return userRepository.save(userPojo); // 会返回一个操作类型
        }
        @Override
        public  User get(Integer id)
        {
            return userRepository.findById(id).orElseThrow(()->{
                throw new IllegalArgumentException("User not found");
            });
        }
        @Override
        public User edit(UserDTO user)
        {
            User userPojo = new User();
            BeanUtils.copyProperties(user,userPojo);
            return userRepository.save(userPojo);
        }
        @Override
        public void delete(Integer id)
        {
            userRepository.deleteById(id);
        }
}

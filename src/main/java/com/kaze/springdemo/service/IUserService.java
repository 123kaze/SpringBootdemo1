package com.kaze.springdemo.service;

import com.kaze.springdemo.pojo.DTO.UserDTO;
import com.kaze.springdemo.pojo.User;

public interface IUserService {
    /**
     *
     * @para user
     */

    User add(UserDTO user);
    User edit(UserDTO user);
    void delete(Integer id);
    User get(Integer id);
}

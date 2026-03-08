package com.kaze.springdemo.repository;

import com.kaze.springdemo.pojo.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
//两个量，一个说明操作数据类型，一个说明主键类型
public interface UserRepository extends CrudRepository<User,Integer> {

}

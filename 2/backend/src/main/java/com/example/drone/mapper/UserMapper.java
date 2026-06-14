
package com.example.drone.mapper;

import com.example.drone.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {

    User findByUsername(String username);

    User findById(Long id);

    int insert(User user);

    int update(User user);

    int deleteById(Long id);
}

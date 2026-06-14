
package com.example.drone.service;

import com.example.drone.entity.User;

public interface UserService {

    User findByUsername(String username);

    User findById(Long id);

    int insert(User user);

    int update(User user);

    int deleteById(Long id);

    boolean login(String username, String password);

    String getEncryptedPassword(String password, String salt);
}

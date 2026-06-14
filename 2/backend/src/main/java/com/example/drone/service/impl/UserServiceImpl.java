
package com.example.drone.service.impl;

import com.example.drone.entity.User;
import com.example.drone.mapper.UserMapper;
import com.example.drone.service.UserService;
import org.apache.shiro.crypto.hash.SimpleHash;
import org.apache.shiro.util.ByteSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private static final String ALGORITHM_NAME = "MD5";
    private static final int HASH_ITERATIONS = 1024;

    @Autowired
    private UserMapper userMapper;

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public User findById(Long id) {
        return userMapper.findById(id);
    }

    @Override
    public int insert(User user) {
        String salt = ByteSource.Util.bytes(user.getUsername()).toHex();
        String encryptedPassword = getEncryptedPassword(user.getPassword(), salt);
        user.setSalt(salt);
        user.setPassword(encryptedPassword);
        user.setRole("admin");
        return userMapper.insert(user);
    }

    @Override
    public int update(User user) {
        return userMapper.update(user);
    }

    @Override
    public int deleteById(Long id) {
        return userMapper.deleteById(id);
    }

    @Override
    public boolean login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user == null) {
            return false;
        }
        String encryptedPassword = getEncryptedPassword(password, user.getSalt());
        return encryptedPassword.equals(user.getPassword());
    }

    @Override
    public String getEncryptedPassword(String password, String salt) {
        return new SimpleHash(ALGORITHM_NAME, password, ByteSource.Util.bytes(salt), HASH_ITERATIONS).toHex();
    }
}

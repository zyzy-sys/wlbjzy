
package com.example.drone.controller;

import com.example.drone.entity.User;
import com.example.drone.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@Validated
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(
            @RequestParam @NotBlank(message = "用户名不能为空") String username,
            @RequestParam @NotBlank(message = "密码不能为空") String password) {
        Map<String, Object> response = new HashMap<>();
        boolean success = userService.login(username, password);
        if (success) {
            response.put("code", 200);
            response.put("message", "登录成功");
            response.put("data", userService.findByUsername(username));
        } else {
            response.put("code", 401);
            response.put("message", "用户名或密码错误");
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@Valid @RequestBody User user) {
        Map<String, Object> response = new HashMap<>();
        try {
            User existingUser = userService.findByUsername(user.getUsername());
            if (existingUser != null) {
                response.put("code", 400);
                response.put("message", "用户名已存在");
                return ResponseEntity.ok(response);
            }
            int result = userService.insert(user);
            if (result > 0) {
                response.put("code", 200);
                response.put("message", "注册成功");
            } else {
                response.put("code", 500);
                response.put("message", "注册失败");
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", "注册失败: " + e.getMessage());
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getUserById(@PathVariable Long id) {
        User user = userService.findById(id);
        Map<String, Object> response = new HashMap<>();
        if (user != null) {
            response.put("code", 200);
            response.put("message", "success");
            response.put("data", user);
        } else {
            response.put("code", 404);
            response.put("message", "用户不存在");
        }
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(@PathVariable Long id, @Valid @RequestBody User user) {
        Map<String, Object> response = new HashMap<>();
        try {
            user.setId(id);
            int result = userService.update(user);
            if (result > 0) {
                response.put("code", 200);
                response.put("message", "更新成功");
            } else {
                response.put("code", 404);
                response.put("message", "用户不存在");
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", "更新失败: " + e.getMessage());
        }
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            int result = userService.deleteById(id);
            if (result > 0) {
                response.put("code", 200);
                response.put("message", "删除成功");
            } else {
                response.put("code", 404);
                response.put("message", "用户不存在");
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", "删除失败: " + e.getMessage());
        }
        return ResponseEntity.ok(response);
    }
}


package com.example.drone.entity;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

@Data
public class User implements Serializable {

    private Long id;

    @NotBlank(message = "用户名不能为空")
    private String username;

    @NotBlank(message = "密码不能为空")
    private String password;

    private String salt;

    private String role;

    private java.sql.Timestamp createdAt;

    private java.sql.Timestamp updatedAt;
}

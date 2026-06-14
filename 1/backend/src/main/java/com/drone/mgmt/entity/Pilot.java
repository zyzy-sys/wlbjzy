package com.drone.mgmt.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("t_pilot")
public class Pilot {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String phone;
    private String licenseNo;
    private Integer level;
    private Integer status;
    @TableLogic
    private Integer deleted;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}

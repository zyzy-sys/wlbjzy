package com.drone.mgmt.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("t_drone")
public class Drone {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String sn;
    private String model;
    private String brand;
    /** 0空闲 1任务中 2维护 3离线 */
    private Integer status;
    private Integer batteryPercent;
    private Integer maxFlightMin;
    private String location;
    @TableLogic
    private Integer deleted;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}

package com.drone.mgmt.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("t_flight_mission")
public class FlightMission {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String missionNo;
    private Long droneId;
    private Long pilotId;
    private String title;
    private String area;
    private LocalDateTime planStart;
    private LocalDateTime planEnd;
    /** 0待执行 1进行中 2已完成 3已取消 */
    private Integer status;
    private String remark;
    @TableLogic
    private Integer deleted;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}

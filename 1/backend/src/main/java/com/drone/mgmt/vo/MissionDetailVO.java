package com.drone.mgmt.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MissionDetailVO {
    private Long id;
    private String missionNo;
    private Long droneId;
    private String droneSn;
    private String droneModel;
    private Long pilotId;
    private String pilotName;
    private String title;
    private String area;
    private LocalDateTime planStart;
    private LocalDateTime planEnd;
    private Integer status;
    private String remark;
}

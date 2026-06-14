
package com.example.drone.entity;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

@Data
public class Drone implements Serializable {

    private Long id;

    @NotBlank(message = "无人机型号不能为空")
    private String model;

    @NotBlank(message = "无人机名称不能为空")
    private String name;

    @NotNull(message = "最大飞行高度不能为空")
    private Integer maxAltitude;

    @NotNull(message = "最大飞行速度不能为空")
    private Integer maxSpeed;

    @NotNull(message = "续航时间不能为空")
    private Integer flightDuration;

    @NotBlank(message = "无人机状态不能为空")
    private String status;

    private String manufacturer;

    private String category;

    private String weight;

    private String payload;

    private String description;

    private java.sql.Timestamp createdAt;

    private java.sql.Timestamp updatedAt;
}

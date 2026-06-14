package com.drone.mgmt.vo;

import lombok.Data;

import java.util.Map;

@Data
public class DashboardVO {
    private long droneTotal;
    private long droneIdle;
    private long droneInMission;
    private long pilotTotal;
    private long missionPending;
    private long missionRunning;
    private long missionCompleted;
    private Map<String, Long> droneByStatus;
}

package com.drone.mgmt.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.drone.mgmt.entity.Drone;
import com.drone.mgmt.entity.FlightMission;
import com.drone.mgmt.entity.Pilot;
import com.drone.mgmt.vo.DashboardVO;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final DroneService droneService;
    private final PilotService pilotService;
    private final MissionService missionService;

    public DashboardService(DroneService droneService, PilotService pilotService, MissionService missionService) {
        this.droneService = droneService;
        this.pilotService = pilotService;
        this.missionService = missionService;
    }

    public DashboardVO summary() {
        DashboardVO vo = new DashboardVO();
        vo.setDroneTotal(droneService.count());
        vo.setDroneIdle(droneService.count(new LambdaQueryWrapper<Drone>().eq(Drone::getStatus, 0)));
        vo.setDroneInMission(droneService.count(new LambdaQueryWrapper<Drone>().eq(Drone::getStatus, 1)));
        vo.setPilotTotal(pilotService.count(new LambdaQueryWrapper<Pilot>().eq(Pilot::getStatus, 1)));
        vo.setMissionPending(missionService.count(new LambdaQueryWrapper<FlightMission>().eq(FlightMission::getStatus, 0)));
        vo.setMissionRunning(missionService.count(new LambdaQueryWrapper<FlightMission>().eq(FlightMission::getStatus, 1)));
        vo.setMissionCompleted(missionService.count(new LambdaQueryWrapper<FlightMission>().eq(FlightMission::getStatus, 2)));

        Map<String, Long> byStatus = new LinkedHashMap<>();
        byStatus.put("空闲", droneService.count(new LambdaQueryWrapper<Drone>().eq(Drone::getStatus, 0)));
        byStatus.put("任务中", droneService.count(new LambdaQueryWrapper<Drone>().eq(Drone::getStatus, 1)));
        byStatus.put("维护", droneService.count(new LambdaQueryWrapper<Drone>().eq(Drone::getStatus, 2)));
        byStatus.put("离线", droneService.count(new LambdaQueryWrapper<Drone>().eq(Drone::getStatus, 3)));
        vo.setDroneByStatus(byStatus);
        return vo;
    }
}

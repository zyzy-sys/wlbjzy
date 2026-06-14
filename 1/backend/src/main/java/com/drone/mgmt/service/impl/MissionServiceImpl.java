package com.drone.mgmt.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.drone.mgmt.entity.Drone;
import com.drone.mgmt.entity.FlightMission;
import com.drone.mgmt.entity.Pilot;
import com.drone.mgmt.mapper.FlightMissionMapper;
import com.drone.mgmt.service.DroneService;
import com.drone.mgmt.service.MissionService;
import com.drone.mgmt.service.PilotService;
import com.drone.mgmt.vo.MissionDetailVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.stream.Collectors;

@Service
public class MissionServiceImpl extends ServiceImpl<FlightMissionMapper, FlightMission> implements MissionService {

    private final DroneService droneService;
    private final PilotService pilotService;

    public MissionServiceImpl(DroneService droneService, PilotService pilotService) {
        this.droneService = droneService;
        this.pilotService = pilotService;
    }

    @Override
    @Transactional
    public MissionDetailVO create(FlightMission mission) {
        if (count(new LambdaQueryWrapper<FlightMission>().eq(FlightMission::getMissionNo, mission.getMissionNo())) > 0) {
            throw new IllegalArgumentException("任务编号已存在");
        }
        droneService.get(mission.getDroneId());
        pilotService.get(mission.getPilotId());
        if (mission.getStatus() == null) mission.setStatus(0);
        save(mission);
        syncDroneStatus(mission.getDroneId(), mission.getStatus());
        return toDetail(mission);
    }

    @Override
    @Transactional
    public MissionDetailVO update(FlightMission mission) {
        FlightMission existing = load(mission.getId());
        if (StringUtils.hasText(mission.getMissionNo()) && !mission.getMissionNo().equals(existing.getMissionNo())) {
            if (count(new LambdaQueryWrapper<FlightMission>().eq(FlightMission::getMissionNo, mission.getMissionNo()).ne(FlightMission::getId, mission.getId())) > 0) {
                throw new IllegalArgumentException("任务编号已存在");
            }
            existing.setMissionNo(mission.getMissionNo());
        }
        Long oldDroneId = existing.getDroneId();
        if (mission.getDroneId() != null) {
            droneService.get(mission.getDroneId());
            existing.setDroneId(mission.getDroneId());
        }
        if (mission.getPilotId() != null) {
            pilotService.get(mission.getPilotId());
            existing.setPilotId(mission.getPilotId());
        }
        if (mission.getTitle() != null) existing.setTitle(mission.getTitle());
        if (mission.getArea() != null) existing.setArea(mission.getArea());
        if (mission.getPlanStart() != null) existing.setPlanStart(mission.getPlanStart());
        if (mission.getPlanEnd() != null) existing.setPlanEnd(mission.getPlanEnd());
        if (mission.getStatus() != null) existing.setStatus(mission.getStatus());
        if (mission.getRemark() != null) existing.setRemark(mission.getRemark());
        updateById(existing);
        if (!oldDroneId.equals(existing.getDroneId())) {
            releaseDrone(oldDroneId);
        }
        syncDroneStatus(existing.getDroneId(), existing.getStatus());
        return toDetail(existing);
    }

    @Override
    public void remove(Long id) {
        FlightMission m = load(id);
        removeById(id);
        releaseDrone(m.getDroneId());
    }

    @Override
    public MissionDetailVO get(Long id) {
        return toDetail(load(id));
    }

    @Override
    public IPage<MissionDetailVO> page(int pageNum, int pageSize, Integer status, String keyword) {
        LambdaQueryWrapper<FlightMission> w = new LambdaQueryWrapper<>();
        w.eq(status != null, FlightMission::getStatus, status);
        if (StringUtils.hasText(keyword)) {
            w.and(q -> q.like(FlightMission::getMissionNo, keyword).or().like(FlightMission::getTitle, keyword));
        }
        w.orderByDesc(FlightMission::getPlanStart);
        IPage<FlightMission> raw = page(new Page<>(pageNum, pageSize), w);
        Page<MissionDetailVO> voPage = new Page<>(raw.getCurrent(), raw.getSize(), raw.getTotal());
        voPage.setRecords(raw.getRecords().stream().map(this::toDetail).collect(Collectors.toList()));
        return voPage;
    }

    @Override
    @Transactional
    public MissionDetailVO updateStatus(Long id, Integer status) {
        FlightMission m = load(id);
        m.setStatus(status);
        updateById(m);
        syncDroneStatus(m.getDroneId(), status);
        return toDetail(m);
    }

    private FlightMission load(Long id) {
        FlightMission m = getById(id);
        if (m == null) throw new IllegalArgumentException("任务不存在");
        return m;
    }

    private void syncDroneStatus(Long droneId, Integer missionStatus) {
        Drone drone = droneService.get(droneId);
        if (missionStatus == null) return;
        switch (missionStatus) {
            case 1 -> drone.setStatus(1);
            case 2, 3 -> drone.setStatus(0);
            default -> { }
        }
        droneService.updateById(drone);
    }

    private void releaseDrone(Long droneId) {
        Drone d = droneService.get(droneId);
        if (d.getStatus() == 1) {
            d.setStatus(0);
            droneService.updateById(d);
        }
    }

    private MissionDetailVO toDetail(FlightMission m) {
        MissionDetailVO vo = new MissionDetailVO();
        vo.setId(m.getId());
        vo.setMissionNo(m.getMissionNo());
        vo.setDroneId(m.getDroneId());
        vo.setPilotId(m.getPilotId());
        vo.setTitle(m.getTitle());
        vo.setArea(m.getArea());
        vo.setPlanStart(m.getPlanStart());
        vo.setPlanEnd(m.getPlanEnd());
        vo.setStatus(m.getStatus());
        vo.setRemark(m.getRemark());
        Drone drone = droneService.getById(m.getDroneId());
        if (drone != null) {
            vo.setDroneSn(drone.getSn());
            vo.setDroneModel(drone.getModel());
        }
        Pilot pilot = pilotService.getById(m.getPilotId());
        if (pilot != null) vo.setPilotName(pilot.getName());
        return vo;
    }
}

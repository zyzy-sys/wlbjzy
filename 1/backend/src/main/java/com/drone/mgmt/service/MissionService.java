package com.drone.mgmt.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.drone.mgmt.entity.FlightMission;
import com.drone.mgmt.vo.MissionDetailVO;

public interface MissionService extends IService<FlightMission> {
    MissionDetailVO create(FlightMission mission);
    MissionDetailVO update(FlightMission mission);
    void remove(Long id);
    MissionDetailVO get(Long id);
    IPage<MissionDetailVO> page(int pageNum, int pageSize, Integer status, String keyword);
    MissionDetailVO updateStatus(Long id, Integer status);
}

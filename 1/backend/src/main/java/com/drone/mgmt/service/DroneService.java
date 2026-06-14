package com.drone.mgmt.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.drone.mgmt.entity.Drone;

public interface DroneService extends IService<Drone> {
    Drone create(Drone drone);
    Drone update(Drone drone);
    void remove(Long id);
    Drone get(Long id);
    IPage<Drone> page(int pageNum, int pageSize, String keyword, Integer status);
}

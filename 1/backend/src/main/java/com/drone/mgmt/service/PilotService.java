package com.drone.mgmt.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.drone.mgmt.entity.Pilot;

public interface PilotService extends IService<Pilot> {
    Pilot create(Pilot pilot);
    Pilot update(Pilot pilot);
    void remove(Long id);
    Pilot get(Long id);
    IPage<Pilot> page(int pageNum, int pageSize, String keyword);
}

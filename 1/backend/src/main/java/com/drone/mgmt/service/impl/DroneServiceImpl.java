package com.drone.mgmt.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.drone.mgmt.entity.Drone;
import com.drone.mgmt.mapper.DroneMapper;
import com.drone.mgmt.service.DroneService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class DroneServiceImpl extends ServiceImpl<DroneMapper, Drone> implements DroneService {

    @Override
    public Drone create(Drone drone) {
        if (count(new LambdaQueryWrapper<Drone>().eq(Drone::getSn, drone.getSn())) > 0) {
            throw new IllegalArgumentException("序列号已存在: " + drone.getSn());
        }
        if (drone.getStatus() == null) drone.setStatus(0);
        if (drone.getBatteryPercent() == null) drone.setBatteryPercent(100);
        save(drone);
        return drone;
    }

    @Override
    public Drone update(Drone drone) {
        Drone existing = get(drone.getId());
        if (StringUtils.hasText(drone.getSn()) && !drone.getSn().equals(existing.getSn())) {
            if (count(new LambdaQueryWrapper<Drone>().eq(Drone::getSn, drone.getSn()).ne(Drone::getId, drone.getId())) > 0) {
                throw new IllegalArgumentException("序列号已存在");
            }
            existing.setSn(drone.getSn());
        }
        if (drone.getModel() != null) existing.setModel(drone.getModel());
        if (drone.getBrand() != null) existing.setBrand(drone.getBrand());
        if (drone.getStatus() != null) existing.setStatus(drone.getStatus());
        if (drone.getBatteryPercent() != null) existing.setBatteryPercent(drone.getBatteryPercent());
        if (drone.getMaxFlightMin() != null) existing.setMaxFlightMin(drone.getMaxFlightMin());
        if (drone.getLocation() != null) existing.setLocation(drone.getLocation());
        updateById(existing);
        return existing;
    }

    @Override
    public void remove(Long id) {
        get(id);
        removeById(id);
    }

    @Override
    public Drone get(Long id) {
        Drone d = getById(id);
        if (d == null) throw new IllegalArgumentException("无人机不存在");
        return d;
    }

    @Override
    public IPage<Drone> page(int pageNum, int pageSize, String keyword, Integer status) {
        LambdaQueryWrapper<Drone> w = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            w.and(q -> q.like(Drone::getSn, keyword).or().like(Drone::getModel, keyword));
        }
        w.eq(status != null, Drone::getStatus, status).orderByDesc(Drone::getUpdateTime);
        return page(new Page<>(pageNum, pageSize), w);
    }
}

package com.drone.mgmt.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.drone.mgmt.entity.Pilot;
import com.drone.mgmt.mapper.PilotMapper;
import com.drone.mgmt.service.PilotService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class PilotServiceImpl extends ServiceImpl<PilotMapper, Pilot> implements PilotService {

    @Override
    public Pilot create(Pilot pilot) {
        if (count(new LambdaQueryWrapper<Pilot>().eq(Pilot::getLicenseNo, pilot.getLicenseNo())) > 0) {
            throw new IllegalArgumentException("执照编号已存在");
        }
        if (pilot.getStatus() == null) pilot.setStatus(1);
        if (pilot.getLevel() == null) pilot.setLevel(1);
        save(pilot);
        return pilot;
    }

    @Override
    public Pilot update(Pilot pilot) {
        Pilot existing = get(pilot.getId());
        if (StringUtils.hasText(pilot.getLicenseNo()) && !pilot.getLicenseNo().equals(existing.getLicenseNo())) {
            if (count(new LambdaQueryWrapper<Pilot>().eq(Pilot::getLicenseNo, pilot.getLicenseNo()).ne(Pilot::getId, pilot.getId())) > 0) {
                throw new IllegalArgumentException("执照编号已存在");
            }
            existing.setLicenseNo(pilot.getLicenseNo());
        }
        if (pilot.getName() != null) existing.setName(pilot.getName());
        if (pilot.getPhone() != null) existing.setPhone(pilot.getPhone());
        if (pilot.getLevel() != null) existing.setLevel(pilot.getLevel());
        if (pilot.getStatus() != null) existing.setStatus(pilot.getStatus());
        updateById(existing);
        return existing;
    }

    @Override
    public void remove(Long id) {
        get(id);
        removeById(id);
    }

    @Override
    public Pilot get(Long id) {
        Pilot p = getById(id);
        if (p == null) throw new IllegalArgumentException("飞手不存在");
        return p;
    }

    @Override
    public IPage<Pilot> page(int pageNum, int pageSize, String keyword) {
        LambdaQueryWrapper<Pilot> w = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            w.and(q -> q.like(Pilot::getName, keyword).or().like(Pilot::getPhone, keyword));
        }
        w.orderByDesc(Pilot::getUpdateTime);
        return page(new Page<>(pageNum, pageSize), w);
    }
}

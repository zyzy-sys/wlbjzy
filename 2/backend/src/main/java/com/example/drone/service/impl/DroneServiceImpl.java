
package com.example.drone.service.impl;

import com.example.drone.entity.Drone;
import com.example.drone.mapper.DroneMapper;
import com.example.drone.service.DroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class DroneServiceImpl implements DroneService {

    @Autowired
    private DroneMapper droneMapper;

    private static final String[] MANUFACTURERS = {"大疆创新", "Parrot", "Autel Robotics", "Yuneec", "Skydio", "DJI", "EHANG", "Zero Zero Robotics"};
    private static final String[] CATEGORIES = {"消费级", "工业级", "农业植保", "测绘勘察", "物流运输", "安防巡检"};
    private static final String[] WEIGHTS = {"0.5kg", "1.0kg", "1.5kg", "2.0kg", "3.0kg", "5.0kg", "10kg"};
    private static final String[] PAYLOADS = {"0.5kg", "1.0kg", "2.0kg", "3.0kg", "5.0kg", "10kg", "20kg"};

    @Override
    public List<Drone> findAll() {
        return droneMapper.findAll();
    }

    @Override
    public Drone findById(Long id) {
        return droneMapper.findById(id);
    }

    @Override
    public Drone findByModel(String model) {
        return droneMapper.findByModel(model);
    }

    @Override
    public List<Drone> findByStatus(String status) {
        return droneMapper.findByStatus(status);
    }

    @Override
    public List<Drone> search(String keyword) {
        return droneMapper.search(keyword);
    }

    @Override
    public int insert(Drone drone) {
        if (drone.getStatus() == null || drone.getStatus().isEmpty()) {
            drone.setStatus("可用");
        }
        Drone aiDrone = generateAIAttributes(drone);
        return droneMapper.insert(aiDrone);
    }

    @Override
    public int update(Drone drone) {
        return droneMapper.update(drone);
    }

    @Override
    public int deleteById(Long id) {
        return droneMapper.deleteById(id);
    }

    @Override
    public int count() {
        return droneMapper.count();
    }

    @Override
    public Drone generateAIAttributes(Drone drone) {
        Random random = new Random();
        
        if (drone.getManufacturer() == null || drone.getManufacturer().isEmpty()) {
            drone.setManufacturer(MANUFACTURERS[random.nextInt(MANUFACTURERS.length)]);
        }
        
        if (drone.getCategory() == null || drone.getCategory().isEmpty()) {
            drone.setCategory(CATEGORIES[random.nextInt(CATEGORIES.length)]);
        }
        
        if (drone.getWeight() == null || drone.getWeight().isEmpty()) {
            drone.setWeight(WEIGHTS[random.nextInt(WEIGHTS.length)]);
        }
        
        if (drone.getPayload() == null || drone.getPayload().isEmpty()) {
            drone.setPayload(PAYLOADS[random.nextInt(PAYLOADS.length)]);
        }
        
        if (drone.getDescription() == null || drone.getDescription().isEmpty()) {
            drone.setDescription(generateDescription(drone));
        }
        
        return drone;
    }

    private String generateDescription(Drone drone) {
        String desc = "该无人机型号为" + drone.getModel() + "，";
        desc += "由" + drone.getManufacturer() + "生产，";
        desc += "属于" + drone.getCategory() + "级无人机。";
        if (drone.getMaxAltitude() != null) {
            desc += "最大飞行高度可达" + drone.getMaxAltitude() + "米，";
        }
        if (drone.getMaxSpeed() != null) {
            desc += "最大飞行速度为" + drone.getMaxSpeed() + "km/h，";
        }
        if (drone.getFlightDuration() != null) {
            desc += "续航时间为" + drone.getFlightDuration() + "分钟。";
        }
        desc += "适用于航拍、测绘、巡检等多种场景。";
        return desc;
    }
}

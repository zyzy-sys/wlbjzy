
package com.example.drone.service;

import com.example.drone.entity.Drone;

import java.util.List;

public interface DroneService {

    List<Drone> findAll();

    Drone findById(Long id);

    Drone findByModel(String model);

    List<Drone> findByStatus(String status);

    List<Drone> search(String keyword);

    int insert(Drone drone);

    int update(Drone drone);

    int deleteById(Long id);

    int count();

    Drone generateAIAttributes(Drone drone);
}

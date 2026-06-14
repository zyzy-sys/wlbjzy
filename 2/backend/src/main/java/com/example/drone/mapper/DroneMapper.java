
package com.example.drone.mapper;

import com.example.drone.entity.Drone;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DroneMapper {

    List<Drone> findAll();

    Drone findById(Long id);

    Drone findByModel(String model);

    List<Drone> findByStatus(String status);

    List<Drone> search(@Param("keyword") String keyword);

    int insert(Drone drone);

    int update(Drone drone);

    int deleteById(Long id);

    int count();
}

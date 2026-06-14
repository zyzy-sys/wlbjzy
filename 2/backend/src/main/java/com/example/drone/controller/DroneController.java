
package com.example.drone.controller;

import com.example.drone.entity.Drone;
import com.example.drone.service.DroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/drones")
@Validated
public class DroneController {

    @Autowired
    private DroneService droneService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllDrones() {
        List<Drone> drones = droneService.findAll();
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", "success");
        response.put("data", drones);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getDroneById(@PathVariable Long id) {
        Drone drone = droneService.findById(id);
        Map<String, Object> response = new HashMap<>();
        if (drone != null) {
            response.put("code", 200);
            response.put("message", "success");
            response.put("data", drone);
        } else {
            response.put("code", 404);
            response.put("message", "无人机不存在");
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchDrones(@RequestParam String keyword) {
        List<Drone> drones = droneService.search(keyword);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", "success");
        response.put("data", drones);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Map<String, Object>> getDronesByStatus(@PathVariable String status) {
        List<Drone> drones = droneService.findByStatus(status);
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", "success");
        response.put("data", drones);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createDrone(@Valid @RequestBody Drone drone) {
        Map<String, Object> response = new HashMap<>();
        try {
            int result = droneService.insert(drone);
            if (result > 0) {
                response.put("code", 200);
                response.put("message", "添加成功");
                response.put("data", drone);
            } else {
                response.put("code", 500);
                response.put("message", "添加失败");
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", "添加失败: " + e.getMessage());
        }
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateDrone(@PathVariable Long id, @Valid @RequestBody Drone drone) {
        Map<String, Object> response = new HashMap<>();
        try {
            drone.setId(id);
            int result = droneService.update(drone);
            if (result > 0) {
                response.put("code", 200);
                response.put("message", "更新成功");
                response.put("data", drone);
            } else {
                response.put("code", 404);
                response.put("message", "无人机不存在");
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", "更新失败: " + e.getMessage());
        }
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteDrone(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            int result = droneService.deleteById(id);
            if (result > 0) {
                response.put("code", 200);
                response.put("message", "删除成功");
            } else {
                response.put("code", 404);
                response.put("message", "无人机不存在");
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", "删除失败: " + e.getMessage());
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/count")
    public ResponseEntity<Map<String, Object>> getDroneCount() {
        int count = droneService.count();
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", "success");
        response.put("data", count);
        return ResponseEntity.ok(response);
    }
}

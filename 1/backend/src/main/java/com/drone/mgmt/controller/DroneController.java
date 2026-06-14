package com.drone.mgmt.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.drone.mgmt.common.ApiResponse;
import com.drone.mgmt.entity.Drone;
import com.drone.mgmt.service.DroneService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/drones")
public class DroneController {

    private final DroneService droneService;

    public DroneController(DroneService droneService) {
        this.droneService = droneService;
    }

    @PostMapping
    public ApiResponse<Drone> create(@RequestBody Drone drone) {
        return ApiResponse.ok(droneService.create(drone));
    }

    @PutMapping
    public ApiResponse<Drone> update(@RequestBody Drone drone) {
        return ApiResponse.ok(droneService.update(drone));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        droneService.remove(id);
        return ApiResponse.ok(null);
    }

    @GetMapping("/{id}")
    public ApiResponse<Drone> get(@PathVariable Long id) {
        return ApiResponse.ok(droneService.get(id));
    }

    @GetMapping("/list")
    public ApiResponse<java.util.List<Drone>> listAll() {
        return ApiResponse.ok(droneService.list());
    }

    @GetMapping("/list")
    public ApiResponse<java.util.List<Drone>> listAll() {
        return ApiResponse.ok(droneService.list());
    }

    @GetMapping
    public ApiResponse<IPage<Drone>> page(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status) {
        return ApiResponse.ok(droneService.page(pageNum, pageSize, keyword, status));
    }
}

package com.drone.mgmt.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.drone.mgmt.common.ApiResponse;
import com.drone.mgmt.entity.Pilot;
import com.drone.mgmt.service.PilotService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pilots")
public class PilotController {

    private final PilotService pilotService;

    public PilotController(PilotService pilotService) {
        this.pilotService = pilotService;
    }

    @PostMapping
    public ApiResponse<Pilot> create(@RequestBody Pilot pilot) {
        return ApiResponse.ok(pilotService.create(pilot));
    }

    @PutMapping
    public ApiResponse<Pilot> update(@RequestBody Pilot pilot) {
        return ApiResponse.ok(pilotService.update(pilot));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        pilotService.remove(id);
        return ApiResponse.ok(null);
    }

    @GetMapping("/{id}")
    public ApiResponse<Pilot> get(@PathVariable Long id) {
        return ApiResponse.ok(pilotService.get(id));
    }

    @GetMapping
    public ApiResponse<IPage<Pilot>> page(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String keyword) {
        return ApiResponse.ok(pilotService.page(pageNum, pageSize, keyword));
    }

    @GetMapping("/list")
    public ApiResponse<java.util.List<Pilot>> listAll() {
        return ApiResponse.ok(pilotService.list());
    }
}

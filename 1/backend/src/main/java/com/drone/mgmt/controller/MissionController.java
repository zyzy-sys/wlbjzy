package com.drone.mgmt.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.drone.mgmt.common.ApiResponse;
import com.drone.mgmt.entity.FlightMission;
import com.drone.mgmt.service.MissionService;
import com.drone.mgmt.vo.MissionDetailVO;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/missions")
public class MissionController {

    private final MissionService missionService;

    public MissionController(MissionService missionService) {
        this.missionService = missionService;
    }

    @PostMapping
    public ApiResponse<MissionDetailVO> create(@RequestBody FlightMission mission) {
        return ApiResponse.ok(missionService.create(mission));
    }

    @PutMapping
    public ApiResponse<MissionDetailVO> update(@RequestBody FlightMission mission) {
        return ApiResponse.ok(missionService.update(mission));
    }

    @PatchMapping("/{id}/status")
    public ApiResponse<MissionDetailVO> updateStatus(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        return ApiResponse.ok(missionService.updateStatus(id, body.get("status")));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        missionService.remove(id);
        return ApiResponse.ok(null);
    }

    @GetMapping("/{id}")
    public ApiResponse<MissionDetailVO> get(@PathVariable Long id) {
        return ApiResponse.ok(missionService.get(id));
    }

    @GetMapping
    public ApiResponse<IPage<MissionDetailVO>> page(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String keyword) {
        return ApiResponse.ok(missionService.page(pageNum, pageSize, status, keyword));
    }
}

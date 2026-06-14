package com.drone.mgmt.controller;

import com.drone.mgmt.common.ApiResponse;
import com.drone.mgmt.service.DashboardService;
import com.drone.mgmt.vo.DashboardVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    public ApiResponse<DashboardVO> summary() {
        return ApiResponse.ok(dashboardService.summary());
    }
}

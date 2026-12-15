package com.libratrack.controller;

import com.libratrack.service.DashboardService;

public class ReportController {

    private final DashboardService dashboardService;

    public ReportController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    public int getTotalBooks() {
        return dashboardService.getTotalBooks();
    }

    public int getAvailableBooks() {
        return dashboardService.getAvailableBooks();
    }

    public int getIssuedBooks() {
        return dashboardService.getIssuedBooks();
    }
}
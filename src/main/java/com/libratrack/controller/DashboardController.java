
package com.libratrack.controller;

import com.libratrack.service.DashboardService;

public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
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

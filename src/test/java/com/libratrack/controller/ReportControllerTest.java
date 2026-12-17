
package com.libratrack.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.libratrack.service.DashboardService;

class ReportControllerTest {

    private DashboardService dashboardService;
    private ReportController reportController;

    @BeforeEach
    void setUp() {
        dashboardService = mock(DashboardService.class);
        reportController = new ReportController(dashboardService);
    }

    @Test
    void testGetTotalBooks() {
        when(dashboardService.getTotalBooks()).thenReturn(100);

        int result = reportController.getTotalBooks();

        assertEquals(100, result);
        verify(dashboardService).getTotalBooks();
    }

    @Test
    void testGetAvailableBooks() {
        when(dashboardService.getAvailableBooks()).thenReturn(75);

        int result = reportController.getAvailableBooks();

        assertEquals(75, result);
        verify(dashboardService).getAvailableBooks();
    }

    @Test
    void testGetIssuedBooks() {
        when(dashboardService.getIssuedBooks()).thenReturn(25);

        int result = reportController.getIssuedBooks();

        assertEquals(25, result);
        verify(dashboardService).getIssuedBooks();
    }
}

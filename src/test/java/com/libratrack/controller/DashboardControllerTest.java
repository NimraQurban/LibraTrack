
package com.libratrack.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.libratrack.service.DashboardService;

class DashboardControllerTest {

    private DashboardService dashboardService;
    private DashboardController dashboardController;

    @BeforeEach
    void setUp() {
        dashboardService = mock(DashboardService.class);
        dashboardController = new DashboardController(dashboardService);
    }

    @Test
    void testGetTotalBooks() {
        when(dashboardService.getTotalBooks()).thenReturn(100);

        int result = dashboardController.getTotalBooks();

        assertEquals(100, result);
        verify(dashboardService).getTotalBooks();
    }

    @Test
    void testGetAvailableBooks() {
        when(dashboardService.getAvailableBooks()).thenReturn(75);

        int result = dashboardController.getAvailableBooks();

        assertEquals(75, result);
        verify(dashboardService).getAvailableBooks();
    }

    @Test
    void testGetIssuedBooks() {
        when(dashboardService.getIssuedBooks()).thenReturn(25);

        int result = dashboardController.getIssuedBooks();

        assertEquals(25, result);
        verify(dashboardService).getIssuedBooks();
    }
}
	
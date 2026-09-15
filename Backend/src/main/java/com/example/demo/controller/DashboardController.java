package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.DashboardSummaryDTO;
import com.example.demo.dto.RecentComplaintDTO;
import com.example.demo.service.DashboardService;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin("*")
public class DashboardController {

	@Autowired
	private DashboardService dashboardService;

	@GetMapping("/summary")
	public DashboardSummaryDTO summary() {
		return dashboardService.getDashboardSummary();
	}

	@GetMapping("/recent-complaints")
	public List<RecentComplaintDTO> recent() {
		return dashboardService.getRecentComplaints();
	}
}

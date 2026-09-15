
package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.DashboardSummaryDTO;
import com.example.demo.dto.RecentComplaintDTO;
import com.example.demo.dto.TodayAttendanceDTO;

public interface DashboardService {

    DashboardSummaryDTO getDashboardSummary();

    List<RecentComplaintDTO> getRecentComplaints();

    List<TodayAttendanceDTO> getTodayAttendance();
}


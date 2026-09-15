package com.example.demo.dto;

public class DashboardSummaryDTO {

    private long totalStudents;
    private long totalRooms;
    private long pendingComplaints;
    private double totalFeeDue;

    public long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public long getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(long totalRooms) {
        this.totalRooms = totalRooms;
    }

    public long getPendingComplaints() {
        return pendingComplaints;
    }

    public void setPendingComplaints(long pendingComplaints) {
        this.pendingComplaints = pendingComplaints;
    }

    public double getTotalFeeDue() {
        return totalFeeDue;
    }

    public void setTotalFeeDue(double totalFeeDue) {
        this.totalFeeDue = totalFeeDue;
    }
}

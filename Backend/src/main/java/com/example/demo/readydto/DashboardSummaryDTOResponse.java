package com.example.demo.readydto;



public class DashboardSummaryDTOResponse {

    private long totalStudents;
    private long totalRooms;
    private long pendingComplaints;
    private Double totalFeeDue;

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

    public Double getTotalFeeDue() {
        return totalFeeDue;
    }

    public void setTotalFeeDue(Double totalFeeDue) {
        this.totalFeeDue = totalFeeDue;
    }
}

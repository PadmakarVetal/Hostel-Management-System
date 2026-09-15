package com.example.demo.model;

import java.time.LocalDate;
import java.util.concurrent.ThreadLocalRandom;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "fees")
public class Fee {

	@Id
	@Column(name = "fee_id", length = 8)
	private Long feeId;

	@NotBlank(message = "PRN number is required")
	@Column(nullable = false)
	private String prnNumber;

	@NotBlank(message = "Student name is required")
	@Column(nullable = false)
	private String studentName;

	@Pattern(regexp = "^[6-9][0-9]{9}$", message = "Invalid mobile number")
	@Column(nullable = false)
	private String mobileNumber;

	@NotNull(message = "Room number is required")
	@Column(nullable = false)
	private Integer roomNumber;

	@Column(unique = true, nullable = false)
	private String receiptNumber;

	@Column(nullable = false)
	private Double totalAmount = 50000.0;

	@NotNull(message = "Paid amount is required")
	private Double paidAmount;

	@Column(nullable = false)
	private Double dueAmount;

	@Column(nullable = false)
	private String status; // PAID / PARTIAL / DUE
	

	private LocalDate paymentDate;

	@PrePersist
	public void onCreate() {
		this.feeId = ThreadLocalRandom.current().nextLong(10_000_000L, 99_999_999L);

		this.receiptNumber = "REC-" + System.currentTimeMillis();
		this.paymentDate = LocalDate.now();
		calculateDueAndStatus();
	}

	@PreUpdate
	public void onUpdate() {
		calculateDueAndStatus();
	}

	private void calculateDueAndStatus() {
		this.dueAmount = totalAmount - paidAmount;

		if (dueAmount <= 0) {
			dueAmount = 0.0;
			status = "PAID";
		} else if (paidAmount > 0) {
			status = "PARTIAL";
		} else {
			status = "DUE";
		}
	}

	// Getters & Setters
	public Long getFeeId() {
		return feeId;
	}

	public String getPrnNumber() {
		return prnNumber;
	}

	public void setPrnNumber(String prnNumber) {
		this.prnNumber = prnNumber;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public Integer getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(Integer roomNumber) {
		this.roomNumber = roomNumber;
	}

	public String getReceiptNumber() {
		return receiptNumber;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public Double getPaidAmount() {
		return paidAmount;
	}

	public void setPaidAmount(Double paidAmount) {
		this.paidAmount = paidAmount;
	}

	public Double getDueAmount() {
		return dueAmount;
	}

	public String getStatus() {
		return status;
	}

	public LocalDate getPaymentDate() {
		return paymentDate;
	}
}

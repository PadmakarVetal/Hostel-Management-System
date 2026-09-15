
package com.example.demo.service;

import java.util.List;

import com.example.demo.readydto.FeeRequestDto;
import com.example.demo.readydto.FeeResponseDto;

public interface FeeService {

	FeeResponseDto createFeeReceipt(FeeRequestDto dto);

	FeeResponseDto getFeeByReceipt(String receiptNumber);

//	FeeResponseDto payFee(String receiptNumber, Double amount);

	List<FeeResponseDto> getFeesByPrn(String prnNumber);

	List<FeeResponseDto> getAllFees();

	FeeResponseDto payFeeByPrn(String prn, Double amount);

}

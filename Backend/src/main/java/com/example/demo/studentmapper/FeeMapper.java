package com.example.demo.studentmapper;



import com.example.demo.model.Fee;
import com.example.demo.readydto.FeeRequestDto;
import com.example.demo.readydto.FeeResponseDto;

public class FeeMapper {

    public static Fee toEntity(FeeRequestDto d){

        Fee f = new Fee();

        f.setPrnNumber(d.getPrnNumber());
        f.setStudentName(d.getStudentName());
        f.setMobileNumber(d.getMobileNumber());
        f.setRoomNumber(d.getRoomNumber());
        f.setPaidAmount(d.getPaidAmount());

        return f;
    }

    public static FeeResponseDto toDto(Fee f){

        FeeResponseDto d = new FeeResponseDto();

        d.setFeeId(f.getFeeId());
        d.setPrnNumber(f.getPrnNumber());
        d.setStudentName(f.getStudentName());
        d.setMobileNumber(f.getMobileNumber());
        d.setRoomNumber(f.getRoomNumber());
        d.setReceiptNumber(f.getReceiptNumber());
        d.setTotalAmount(f.getTotalAmount());
        d.setPaidAmount(f.getPaidAmount());
        d.setDueAmount(f.getDueAmount());
        d.setStatus(f.getStatus());
        d.setPaymentDate(f.getPaymentDate());

        return d;
    }
}

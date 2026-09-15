package com.example.demo.serviceImpl;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.gmail.EmailService;
import com.example.demo.model.Fee;
import com.example.demo.model.Student;
import com.example.demo.readydto.FeeRequestDto;
import com.example.demo.readydto.FeeResponseDto;
import com.example.demo.repository.FeeRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.FeeService;
import com.example.demo.service.ReceiptService;
import com.example.demo.studentmapper.FeeMapper;

@Service
public class FeeServiceImpl implements FeeService {

    @Autowired
    private FeeRepository feeRepository;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private ReceiptService receiptService;

    @Autowired
    private EmailService emailService;


    @Override
    public FeeResponseDto createFeeReceipt(FeeRequestDto dto){

        Fee fee = FeeMapper.toEntity(dto);

        return FeeMapper.toDto(feeRepository.save(fee));
    }

    @Override
    public FeeResponseDto getFeeByReceipt(String receipt){

        Fee fee = feeRepository.findByReceiptNumber(receipt)
            .orElseThrow(() ->
                new ResourceNotFoundException("Receipt not found"));

        return FeeMapper.toDto(fee);
    }


    @Override
    public FeeResponseDto payFeeByPrn(String prn, Double amount){

        // 1️⃣ Find Student
        Student student = studentRepository.findById(prn)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // 2️⃣ Get existing fees for student
        List<Fee> fees = feeRepository.findByPrnNumber(prn);

        Fee fee;

        if(!fees.isEmpty()){
            // Get latest fee record
            fee = fees.get(fees.size() - 1);
        } else {

            // 🔥 Create new fee record if not exists
            fee = new Fee();
            fee.setPrnNumber(student.getPrnNumber());
            fee.setStudentName(student.getName());
            fee.setMobileNumber(student.getMobileNumber());
            fee.setRoomNumber(student.getRoomNumber());
            fee.setPaidAmount(0.0);

            fee = feeRepository.save(fee);
        }

        // 3️⃣ Validate payment amount
        Double due = fee.getTotalAmount() - fee.getPaidAmount();

        if(amount == null || amount <= 0){
            throw new RuntimeException("Invalid payment amount");
        }

        if(amount > due){
            throw new RuntimeException("Payment exceeds remaining due amount");
        }

        // 4️⃣ Add payment
        fee.setPaidAmount(fee.getPaidAmount() + amount);

        // 5️⃣ Save updated fee
        fee = feeRepository.save(fee);

        // 6️⃣ Generate PDF Receipt
        byte[] pdf = receiptService.generateReceipt(
                fee.getReceiptNumber(),
                fee.getStudentName(),
                fee.getPrnNumber(),
                fee.getPaidAmount(),
                fee.getDueAmount()
//                fee.getStatus()
        );

        // 7️⃣ Send Receipt Email
        try {
            emailService.sendReceiptEmail(
                    student.getEmail(),
                    pdf,
                    fee.getReceiptNumber()
            );
        } catch (Exception e) {
            System.out.println("Receipt email failed: " + e.getMessage());
        }

        // 8️⃣ Return DTO
        return FeeMapper.toDto(fee);
    }


    @Override
    public List<FeeResponseDto> getFeesByPrn(String prn){

        // Step 1: Find student
        Student student = studentRepository.findById(prn)
            .orElseThrow(() -> new RuntimeException("Student not found"));

        // Step 2: Find fees
        List<Fee> fees = feeRepository.findByPrnNumber(prn);

        // If fee exists → return mapped DTO
        if(!fees.isEmpty()){
            return fees.stream()
                .map(FeeMapper::toDto)
                .toList();
        }

        // Step 3: Fee not exists → build DTO from Student
        FeeResponseDto dto = new FeeResponseDto();

        dto.setPrnNumber(student.getPrnNumber());
        dto.setStudentName(student.getName());
        dto.setRoomNumber(student.getRoomNumber());
        dto.setTotalAmount(50000.0);
        dto.setPaidAmount(0.0);
        dto.setDueAmount(50000.0);

        return List.of(dto);
    }


    @Override
    public List<FeeResponseDto> getAllFees(){

        return feeRepository.findAll()
            .stream()
            .map(FeeMapper::toDto)
            .toList();
    }
}

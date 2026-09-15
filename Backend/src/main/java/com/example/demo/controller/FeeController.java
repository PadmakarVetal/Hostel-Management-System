package com.example.demo.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.gmail.EmailService;
import com.example.demo.readydto.FeeRequestDto;
import com.example.demo.readydto.FeeResponseDto;
import com.example.demo.service.FeeService;

@RestController
@RequestMapping("/api/fees")
@CrossOrigin("*")
public class FeeController {

    @Autowired
    private FeeService feeService;
    
    @Autowired
    private EmailService emailService;

    @PostMapping
    public ResponseEntity<FeeResponseDto>
    create(@RequestBody FeeRequestDto dto){

        return ResponseEntity.ok(feeService.createFeeReceipt(dto));
    }

    @GetMapping("/receipt/{receipt}")
    public ResponseEntity<FeeResponseDto>
    byReceipt(@PathVariable String receipt){

        return ResponseEntity.ok(
            feeService.getFeeByReceipt(receipt));
    }

    @PutMapping("/pay/prn/{prn}")
    public ResponseEntity<FeeResponseDto> payByPrn(
            @PathVariable String prn,
            @RequestParam Double amount){

        return ResponseEntity.ok(
            feeService.payFeeByPrn(prn, amount)
        );
    }


    @GetMapping("/student/{prn}")
    public ResponseEntity<List<FeeResponseDto>>
    byPrn(@PathVariable String prn){

        return ResponseEntity.ok(
            feeService.getFeesByPrn(prn));
    }

    @GetMapping
    public ResponseEntity<List<FeeResponseDto>>
    all(){

        return ResponseEntity.ok(
            feeService.getAllFees());
    }
    @PostMapping("/sendReceipt")
    public ResponseEntity<String> sendReceiptEmail(
            @RequestParam("file") MultipartFile file,
            @RequestParam("email") String email) {

        try {

            byte[] pdfBytes = file.getBytes();

            emailService.sendReceiptEmail(email, pdfBytes, "Generated");

            return ResponseEntity.ok("Receipt emailed successfully");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Email sending failed");
        }
    }
}

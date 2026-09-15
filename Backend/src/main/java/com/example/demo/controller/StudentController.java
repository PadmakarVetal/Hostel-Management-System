package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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

import com.example.demo.gmail.EmailService;
//import com.example.demo.gmail.EmailService;
import com.example.demo.model.Student;
import com.example.demo.readydto.StudentRequestDto;
import com.example.demo.readydto.StudentResponseDto;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;


@RestController
@RequestMapping("/api/students")
@CrossOrigin("*")
public class StudentController {

	

	
	private Map<String, OtpData> otpStore = new HashMap<>();;  // this for otp

	
    @Autowired
    private StudentService studentService;
    @Autowired
    private StudentRepository studentRepository;

  
    
    
    // add student
    @PostMapping
    public ResponseEntity<StudentResponseDto> addStudent(
            @RequestBody StudentRequestDto dto) {

    	 StudentResponseDto savedStudent = studentService.addStudent(dto);

    	 try {
    	        // ✅ Send Login Details Email
    	        emailService.sendStudentLoginDetails(
    	                savedStudent.getEmail(),
    	                savedStudent.getEmail(),
    	                savedStudent.getMobileNumber()
    	        );
    	    } catch (Exception e) {
    	        System.out.println("Email sending failed: " + e.getMessage());
    	    }

    	    return ResponseEntity.ok(savedStudent);
    }

    // get student by prn
    @GetMapping("/{prn}")
    public ResponseEntity<StudentResponseDto> getStudent(@PathVariable String prn) {

        return ResponseEntity.ok(studentService.getStudentByPrn(prn));
    }

    // get all student
    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudents() {

        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Uupdate student
    @PutMapping("/{prn}")
    public ResponseEntity<StudentResponseDto> updateStudent(
            @PathVariable String prn,
            @RequestBody StudentRequestDto dto) {

        return ResponseEntity.ok(studentService.updateStudent(prn, dto));
    }

    // assign room
    @PutMapping("/{prn}/assign/{room}")
    public ResponseEntity<StudentResponseDto> assignRoom(
            @PathVariable String prn,
            @PathVariable Integer room) {

        return ResponseEntity.ok(studentService.assignRoom(prn, room));
    }
    @PostMapping("/student/login")
    public ResponseEntity<?> studentLogin(@RequestBody Map<String,String> data){

        String email = data.get("email");
        String mob = data.get("password");

        Optional<Student> student =
                studentRepository.findByEmailAndMobileNumber(email, mob);


        if(student.isPresent()){
            return ResponseEntity.ok(student.get());
        }

        return ResponseEntity.status(401).body("Invalid Credentials");
    }
    
    
//   otp Section
    @Autowired
    private EmailService emailService;
    
    @PostMapping("/sendMail")
    public String sendMail(@RequestParam String email){

        email = email.trim();   // ⭐ IMPORTANT

        String otp = String.valueOf((int)(Math.random()*900000)+100000);
        long expiryTime = System.currentTimeMillis() + (5 * 60 * 1000);

        otpStore.put(email, new OtpData(otp, expiryTime));

        System.out.println("Generated OTP: " + otp); // DEBUG

        emailService.sendOtpMail(email, otp);

        return "OTP Sent Successfully";
    }
    @PostMapping("/verifyOtp")
    public ResponseEntity<String> verifyOtp(@RequestParam String email,
                                            @RequestParam String otp){

        email = email.trim();   // ⭐ ADD THIS
        otp = otp.trim();       // ⭐ ADD THIS

        OtpData otpData = otpStore.get(email);

        if (otpData == null) {
            return ResponseEntity.badRequest().body("OTP not found");
        }

        if (System.currentTimeMillis() > otpData.getExpiryTime()) {
            otpStore.remove(email);
            return ResponseEntity.badRequest().body("OTP Expired");
        }

        if (otpData.getOtp().equals(otp)) {
            otpStore.remove(email);
            return ResponseEntity.ok("OTP Verified Successfully");
        }

        return ResponseEntity.badRequest().body("Invalid OTP");
    }
    
    static class OtpData {

        private String otp;
        private long expiryTime;

        public OtpData(String otp, long expiryTime) {
            this.otp = otp;
            this.expiryTime = expiryTime;
        }

        public String getOtp() {
            return otp;
        }

        public long getExpiryTime() {
            return expiryTime;
        }
    }
}


package com.example.demo.serviceImpl;



import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Attendance;
import com.example.demo.model.Student;
import com.example.demo.readydto.AttendanceResponseDto;
import com.example.demo.repository.AttendanceRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.AttendanceService;
import com.example.demo.studentmapper.AttendanceMapper;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<AttendanceResponseDto> getTodayAttendance(Integer roomNumber){

        LocalDate today = LocalDate.now();

        List<Student> students =
            studentRepository.findByRoomNumber(roomNumber);

        return students.stream().map(s -> {

            AttendanceResponseDto dto = new AttendanceResponseDto();
            dto.setStudentPrn(s.getPrnNumber());
            dto.setStudentName(s.getName());
            dto.setRoomNumber(roomNumber);

            boolean present =
                attendanceRepository.existsByStudentPrnAndDate(
                    s.getPrnNumber(), today);

            dto.setStatus(present ? "PRESENT" : "ABSENT");

            return dto;

        }).toList();
    }

    @Override
    public void saveTodayAttendance(List<AttendanceResponseDto> list){

        LocalDate today = LocalDate.now();

        list.forEach(d -> {

            attendanceRepository
                .findByRoomNumberAndStudentPrnAndDate(
                    d.getRoomNumber(),
                    d.getStudentPrn(),
                    today
                )
                .ifPresent(attendanceRepository::delete);

            Attendance a = AttendanceMapper.toEntity(d);
            a.setRoomNumber(d.getRoomNumber());
            a.setDate(today);
            a.setDay(today.getDayOfWeek().name());

            attendanceRepository.save(a);
        });
    }


}

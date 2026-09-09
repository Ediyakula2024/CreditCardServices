package com.example.Attendance_Service.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Attendance_Service.entity.EmployeeAttendence;

public interface AttendenceRepo extends JpaRepository<EmployeeAttendence,Long>{
	List<EmployeeAttendence> findByEmployeeId(Long employeeId);
	Optional<EmployeeAttendence> findByEmployeeIdAndAttendanceDate(
	        Long employeeId,
	        LocalDate attendanceDate);

}

package com.example.Attendance_Service.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Attendance_Service.entity.EmployeeAttendence;
import com.example.Attendance_Service.repository.AttendenceRepo;
import com.example.Attendance_Service.service.AttendenceMethods;

@Service
public class AttendenceImpl implements AttendenceMethods{
	
	private final AttendenceRepo repo;
	
	public AttendenceImpl(AttendenceRepo repo){
		this.repo=repo;
	}

	@Override
	public EmployeeAttendence markAttendance(EmployeeAttendence attendance) {

	    Optional<EmployeeAttendence> existing =
	            repo.findByEmployeeIdAndAttendanceDate(
	                    attendance.getEmployeeId(),
	                    attendance.getAttendanceDate());

	    if (existing.isPresent()) {
	        throw new RuntimeException("Attendance already marked for today");
	    }

	    return repo.save(attendance);
	}

	@Override
	public List<EmployeeAttendence> getAttendanceByEmployee(Long employeeId) {
		return repo.findByEmployeeId(employeeId);
	}

	@Override
	public List<EmployeeAttendence> getAllAttendance() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

}

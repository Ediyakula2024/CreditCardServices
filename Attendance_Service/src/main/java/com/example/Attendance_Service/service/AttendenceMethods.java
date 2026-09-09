package com.example.Attendance_Service.service;

import java.util.List;

import com.example.Attendance_Service.entity.EmployeeAttendence;

public interface AttendenceMethods {
	EmployeeAttendence markAttendance(EmployeeAttendence attendance);

    List<EmployeeAttendence> getAttendanceByEmployee(Long employeeId);

    List<EmployeeAttendence> getAllAttendance();

}

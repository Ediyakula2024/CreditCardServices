package com.example.Attendance_Service.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Attendance_Service.entity.EmployeeAttendence;
import com.example.Attendance_Service.service.AttendenceMethods;

@RestController
public class AttendanceController {

    private final AttendenceMethods service;

    public AttendanceController(AttendenceMethods service) {
        this.service = service;
    }

    @PostMapping("/mark")
    public ResponseEntity<EmployeeAttendence> markAttendance(
            @RequestBody EmployeeAttendence attendance,
            Authentication authentication) {

        Long employeeId =
                (Long) authentication.getPrincipal();

        attendance.setEmployeeId(employeeId);

        attendance.setAttendanceDate(LocalDate.now());

        attendance.setMarkedAt(LocalDateTime.now());

        return ResponseEntity.ok(
                service.markAttendance(attendance)
        );
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<EmployeeAttendence>> getAttendanceByEmployee(
            @PathVariable Long employeeId,
            Authentication authentication) {

        Long loggedInEmployeeId =
                (Long) authentication.getPrincipal();

        boolean isAdmin =
                authentication.getAuthorities().stream()
                        .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!isAdmin && !loggedInEmployeeId.equals(employeeId)) {
            return ResponseEntity.status(403).build();
        }

        return ResponseEntity.ok(
                service.getAttendanceByEmployee(employeeId)
        );
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all")
    public ResponseEntity<List<EmployeeAttendence>>
            getAllAttendance() {

        return ResponseEntity.ok(
                service.getAllAttendance()
        );
    }
}
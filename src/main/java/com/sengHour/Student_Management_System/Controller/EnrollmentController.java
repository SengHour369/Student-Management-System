package com.sengHour.Student_Management_System.Controller;

import com.sengHour.Student_Management_System.DTO.ApiResponse;
import com.sengHour.Student_Management_System.DTO.EnrollmentDto;
import com.sengHour.Student_Management_System.Service.EnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<EnrollmentDto>>> getAllEnrollments() {
        List<EnrollmentDto> enrollments = enrollmentService.getAllEnrollments();
        return ResponseEntity.ok(new ApiResponse<>(true, "Enrollments retrieved successfully", enrollments));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EnrollmentDto>> getEnrollmentById(@PathVariable Long id) {
        EnrollmentDto enrollment = enrollmentService.getEnrollmentById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Enrollment retrieved successfully", enrollment));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<EnrollmentDto>> createEnrollment(@Valid @RequestBody EnrollmentDto enrollmentDto) {
        EnrollmentDto createdEnrollment = enrollmentService.createEnrollment(enrollmentDto);
        return new ResponseEntity<>(new ApiResponse<>(true, "Enrollment created successfully", createdEnrollment), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EnrollmentDto>> updateEnrollment(@PathVariable Long id, @Valid @RequestBody EnrollmentDto enrollmentDto) {
        EnrollmentDto updatedEnrollment = enrollmentService.updateEnrollment(id, enrollmentDto);
        return ResponseEntity.ok(new ApiResponse<>(true, "Enrollment updated successfully", updatedEnrollment));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEnrollment(@PathVariable Long id) {
        enrollmentService.deleteEnrollment(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Enrollment deleted successfully", null));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<ApiResponse<List<EnrollmentDto>>> getEnrollmentsByStudent(@PathVariable Long studentId) {
        List<EnrollmentDto> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Student enrollments retrieved successfully", enrollments));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<ApiResponse<List<EnrollmentDto>>> getEnrollmentsByCourse(@PathVariable Long courseId) {
        List<EnrollmentDto> enrollments = enrollmentService.getEnrollmentsByCourse(courseId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Course enrollments retrieved successfully", enrollments));
    }
}
package com.sengHour.Student_Management_System.Controller;


import com.sengHour.Student_Management_System.DTO.ApiResponse;
import com.sengHour.Student_Management_System.DTO.CourseDto;
import com.sengHour.Student_Management_System.Model.Department;
import com.sengHour.Student_Management_System.Service.DepartmentService;
import com.student.management.dto.StudentDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Department>>> getAllDepartments() {
        List<Department> departments = departmentService.getAllDepartments();
        return ResponseEntity.ok(new ApiResponse<>(true, "Departments retrieved successfully", departments));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Department>> getDepartmentById(@PathVariable Long id) {
        Department department = departmentService.getDepartmentById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Department retrieved successfully", department));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Department>> createDepartment(@Valid @RequestBody Department department) {
        Department createdDepartment = departmentService.createDepartment(department);
        return new ResponseEntity<>(new ApiResponse<>(true, "Department created successfully", createdDepartment), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Department>> updateDepartment(@PathVariable Long id, @Valid @RequestBody Department department) {
        Department updatedDepartment = departmentService.updateDepartment(id, department);
        return ResponseEntity.ok(new ApiResponse<>(true, "Department updated successfully", updatedDepartment));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Department deleted successfully", null));
    }

    @GetMapping("/{id}/students")
    public ResponseEntity<ApiResponse<List<StudentDto>>> getDepartmentStudents(@PathVariable Long id) {
        List<StudentDto> students = departmentService.getStudentsByDepartment(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Department students retrieved successfully", students));
    }

    @GetMapping("/{id}/courses")
    public ResponseEntity<ApiResponse<List<CourseDto>>> getDepartmentCourses(@PathVariable Long id) {
        List<CourseDto> courses = departmentService.getCoursesByDepartment(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Department courses retrieved successfully", courses));
    }
}
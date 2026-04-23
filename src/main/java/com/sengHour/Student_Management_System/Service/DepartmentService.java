package com.sengHour.Student_Management_System.Service;


import com.sengHour.Student_Management_System.DTO.CourseDto;
import com.sengHour.Student_Management_System.Model.Department;
import com.sengHour.Student_Management_System.Repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }

    @Transactional
    public Department createDepartment(Department department) {
        if (departmentRepository.existsByDepartmentCode(department.getDepartmentCode())) {
            throw new RuntimeException("Department code already exists");
        }
        return departmentRepository.save(department);
    }

    @Transactional
    public Department updateDepartment(Long id, Department departmentDetails) {
        Department department = getDepartmentById(id);
        department.setDepartmentName(departmentDetails.getDepartmentName());
        department.setLocation(departmentDetails.getLocation());
        return departmentRepository.save(department);
    }

    @Transactional
    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }

    public List<com.student.management.dto.StudentDto> getStudentsByDepartment(Long departmentId) {
        return studentService.getStudentsByDepartment(departmentId);
    }

    public List<CourseDto> getCoursesByDepartment(Long departmentId) {
        return courseService.getAllCourses().stream()
                .filter(course -> course.getDepartmentId() != null && course.getDepartmentId().equals(departmentId))
                .collect(Collectors.toList());
    }
}
package com.sengHour.Student_Management_System.Service;


import com.sengHour.Student_Management_System.DTO.EnrollmentDto;
import com.sengHour.Student_Management_System.Model.Course;
import com.sengHour.Student_Management_System.Model.Enrollment;
import com.sengHour.Student_Management_System.Model.Student;
import com.sengHour.Student_Management_System.Repository.CourseRepository;
import com.sengHour.Student_Management_System.Repository.EnrollmentRepository;
import com.sengHour.Student_Management_System.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public List<EnrollmentDto> getAllEnrollments() {
        return enrollmentRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public EnrollmentDto getEnrollmentById(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found with id: " + id));
        return convertToDto(enrollment);
    }

    @Transactional
    public EnrollmentDto createEnrollment(EnrollmentDto enrollmentDto) {
        if (enrollmentRepository.existsByStudentIdAndCourseId(enrollmentDto.getStudentId(), enrollmentDto.getCourseId())) {
            throw new RuntimeException("Student is already enrolled in this course");
        }

        Student student = studentRepository.findById(enrollmentDto.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(enrollmentDto.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollmentDate(enrollmentDto.getEnrollmentDate());
        enrollment.setGrade(enrollmentDto.getGrade());
        enrollment.setSemester(enrollmentDto.getSemester());

        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);
        return convertToDto(savedEnrollment);
    }

    @Transactional
    public EnrollmentDto updateEnrollment(Long id, EnrollmentDto enrollmentDto) {
        Enrollment existingEnrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found with id: " + id));

        existingEnrollment.setGrade(enrollmentDto.getGrade());
        existingEnrollment.setSemester(enrollmentDto.getSemester());

        Enrollment updatedEnrollment = enrollmentRepository.save(existingEnrollment);
        return convertToDto(updatedEnrollment);
    }

    @Transactional
    public void deleteEnrollment(Long id) {
        if (!enrollmentRepository.existsById(id)) {
            throw new RuntimeException("Enrollment not found with id: " + id);
        }
        enrollmentRepository.deleteById(id);
    }

    public List<EnrollmentDto> getEnrollmentsByStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<EnrollmentDto> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private EnrollmentDto convertToDto(Enrollment enrollment) {
        EnrollmentDto dto = new EnrollmentDto();
        dto.setId(enrollment.getId());
        dto.setStudentId(enrollment.getStudent().getId());
        dto.setStudentName(enrollment.getStudent().getFirstName() + " " + enrollment.getStudent().getLastName());
        dto.setCourseId(enrollment.getCourse().getId());
        dto.setCourseName(enrollment.getCourse().getCourseName());
        dto.setEnrollmentDate(enrollment.getEnrollmentDate());
        dto.setGrade(enrollment.getGrade());
        dto.setSemester(enrollment.getSemester());
        return dto;
    }
}
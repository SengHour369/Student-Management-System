package com.sengHour.Student_Management_System.Repository;


import com.sengHour.Student_Management_System.Model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> findByCourseCode(String courseCode);

    List<Course> findByCourseNameContainingIgnoreCase(String courseName);

    List<Course> findByDepartmentId(Long departmentId);

    boolean existsByCourseCode(String courseCode);
}
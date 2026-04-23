package com.sengHour.Student_Management_System.Repository;

import com.sengHour.Student_Management_System.Model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudentId(Long studentId);

    List<Enrollment> findByCourseId(Long courseId);

    Optional<Enrollment> findByStudentIdAndCourseId(Long studentId, Long courseId);

    @Query("SELECT e FROM Enrollment e WHERE e.student.id = :studentId AND e.semester = :semester")
    List<Enrollment> findEnrollmentsByStudentAndSemester(@Param("studentId") Long studentId, @Param("semester") Integer semester);

    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
}
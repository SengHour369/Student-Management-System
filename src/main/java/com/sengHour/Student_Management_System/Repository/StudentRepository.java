package com.sengHour.Student_Management_System.Repository;

import com.sengHour.Student_Management_System.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Long> {
    Optional<Student> findByEmail(String email);
    List<Student> findByLastNameContainingIgnoreCase(String lastName);
    List<Student> findByDepartment(String department);
   @Query("SELECT s FROM Student s WHERE s.department.departmentCode = :depart")
    List<Student> findByDepartmentCode(@Param("deptCode") String depart);
   boolean existsByEmail(String email);
    List<Student> findByDepartmentId(Long departmentId);
}

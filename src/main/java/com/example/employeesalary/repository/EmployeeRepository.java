package com.example.employeesalary.repository;

import com.example.employeesalary.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("""
           select e from Employee e
           where lower(e.fullName) like lower(concat('%', :keyword, '%'))
              or lower(e.email)    like lower(concat('%', :keyword, '%'))
           """)
    List<Employee> search(@Param("keyword") String keyword);

    Optional<Employee> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);
}

package com.example.employeesalary.service;

import com.example.employeesalary.entity.Employee;
import com.example.employeesalary.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo) { this.repo = repo; }

    public List<Employee> list(String q){
        return (q == null || q.isBlank()) ? repo.findAll() : repo.search(q.trim());
    }
    public Employee get(Long id){ return repo.findById(id).orElseThrow(); }
    public Employee save(Employee e){ return repo.save(e); }
    public void delete(Long id){ repo.deleteById(id); }

    // ---- thêm các helper cho kiểm tra trùng email
    public Optional<Employee> findByEmail(String email) {
        return repo.findByEmailIgnoreCase(email);
    }
    public boolean emailTakenForCreate(String email) {
        return repo.existsByEmailIgnoreCase(email);
    }
    public boolean emailTakenForUpdate(Long id, String email) {
        return repo.findByEmailIgnoreCase(email)
                .filter(ex -> !ex.getId().equals(id))
                .isPresent();
    }
}

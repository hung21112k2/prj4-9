package com.example.employeesalary.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String fullName;

    @NotBlank
    @Email
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String position;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be > 0")
    @Digits(integer = 12, fraction = 2)
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal baseSalary;

    @PastOrPresent
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Column(nullable = false)
    private LocalDate hireDate = LocalDate.now();

    // ===== Constructors =====
    public Employee() {
    }

    public Employee(Long id, String fullName, String email, String position, BigDecimal baseSalary, LocalDate hireDate) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.position = position;
        this.baseSalary = baseSalary;
        this.hireDate = hireDate;
    }

    // ===== Lifecycle =====
    @PrePersist
    protected void onCreate() {
        if (hireDate == null) {
            hireDate = LocalDate.now();
        }
    }

    // ===== Getters/Setters =====
    public Long getId() {
        return id;
    }
    public void setId(Long id) { this.id = id; }

    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) { this.email = email; }

    public String getPosition() {
        return position;
    }
    public void setPosition(String position) { this.position = position; }

    public BigDecimal getBaseSalary() {
        return baseSalary;
    }
    public void setBaseSalary(BigDecimal baseSalary) { this.baseSalary = baseSalary; }

    public LocalDate getHireDate() {
        return hireDate;
    }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
}

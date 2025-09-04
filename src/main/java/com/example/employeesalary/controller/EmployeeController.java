package com.example.employeesalary.controller;

import com.example.employeesalary.entity.Employee;
import com.example.employeesalary.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.NoSuchElementException;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // LIST + SEARCH
    @GetMapping
    public String list(@RequestParam(required = false) String q, Model m) {
        m.addAttribute("employees", service.list(q));
        m.addAttribute("q", q);
        return "employees/list";
    }

    // CREATE FORM
    @GetMapping("/new")
    public String createForm(Model m) {
        m.addAttribute("employee", new Employee());
        return "employees/form";
    }

    // CREATE
    @PostMapping
    public String save(@Valid @ModelAttribute("employee") Employee e,
                       BindingResult r,
                       RedirectAttributes ra) {
        // kiểm tra trùng email trước khi lưu
        if (service.emailTakenForCreate(e.getEmail())) {
            r.rejectValue("email", "duplicate", "Email đã tồn tại");
        }
        if (r.hasErrors()) return "employees/form";

        service.save(e);
        ra.addFlashAttribute("msg", "Tạo nhân viên thành công");
        return "redirect:/employees";
    }

    // EDIT FORM
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model m) {
        m.addAttribute("employee", service.get(id));
        return "employees/form";
    }

    // UPDATE
    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("employee") Employee e,
                         BindingResult r,
                         RedirectAttributes ra) {
        if (service.emailTakenForUpdate(id, e.getEmail())) {
            r.rejectValue("email", "duplicate", "Email đã tồn tại");
        }
        if (r.hasErrors()) return "employees/form";

        e.setId(id);
        service.save(e);
        ra.addFlashAttribute("msg", "Cập nhật nhân viên thành công");
        return "redirect:/employees";
    }

    // VIEW DETAIL
    @GetMapping("/{id}")
    public String view(@PathVariable Long id, Model m) {
        m.addAttribute("employee", service.get(id));
        return "employees/view";
    }

    // DELETE (POST)
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.delete(id);
        ra.addFlashAttribute("msg", "Đã xóa nhân viên");
        return "redirect:/employees";
    }

    // Not found -> về list
    @ExceptionHandler(NoSuchElementException.class)
    public String notFound(RedirectAttributes ra) {
        ra.addFlashAttribute("msg", "Không tìm thấy nhân viên");
        return "redirect:/employees";
    }

    // Phòng khi DB vẫn bắn lỗi unique (ví dụ submit song song)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public String handleSql(DataIntegrityViolationException ex, RedirectAttributes ra) {
        ra.addFlashAttribute("msg", "Email đã tồn tại");
        return "redirect:/employees";
    }
}

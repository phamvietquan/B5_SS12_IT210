package com.example.b5_ss12_it210.controller;

import com.example.b5_ss12_it210.model.Doctor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    private static List<Doctor> doctors = new ArrayList<>();

    static {
        doctors.add(new Doctor("D001", "BS. Nguyễn Văn A", "Nội khoa", 10, "0988566154", "Hà Nội", "2020-01-01", "avatar1.png"));
        doctors.add(new Doctor("D002", "BS. Trần Thị B", "Nhi khoa", 5, "0798981710", "Đà Nẵng", "2022-05-15", "avatar2.png"));
    }

    @GetMapping
    public String listDoctors(Model model) {
        model.addAttribute("doctors", doctors);
        return "doctor-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        model.addAttribute("title", "Thêm bác sĩ mới");
        return "doctor-form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model) {
        Optional<Doctor> doctor = doctors.stream().filter(d -> d.getId().equals(id)).findFirst();
        if (doctor.isPresent()) {
            model.addAttribute("doctor", doctor.get());
            model.addAttribute("title", "Cập nhật thông tin");
            return "doctor-form";
        }
        return "redirect:/doctors";
    }

    @PostMapping("/save")
    public String saveDoctor(@ModelAttribute Doctor doctor) {
        doctors.removeIf(d -> d.getId().equals(doctor.getId()));
        doctors.add(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/search")
    public String search(@RequestParam String phone, Model model) {
        List<Doctor> result = doctors.stream()
                .filter(d -> d.getPhone().contains(phone))
                .toList();
        model.addAttribute("doctors", result);
        return "doctor-list";
    }
}
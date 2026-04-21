package com.example.b5_ss12_it210.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {
    private String id;
    private String name;
    private String specialty;
    private int experienceYears;
    private String phone;
    private String address;
    private String hireDate;
    private String avatar;
}

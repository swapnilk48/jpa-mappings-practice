package com.practice.hospitalmgmt.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(
        name = "department",
        indexes = {
                @Index(name = "department_name", columnList = "deptName"),
        }
)
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String deptName;

    @OneToOne
    @JoinColumn(nullable = false, unique = true)
    private Doctor headOfDepartment;

    @ManyToMany
    @JoinTable(name = "department_doctor")
    private List<Doctor> doctors = new ArrayList<>();
}

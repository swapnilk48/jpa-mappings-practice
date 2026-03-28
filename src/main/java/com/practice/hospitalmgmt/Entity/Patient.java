package com.practice.hospitalmgmt.Entity;

import com.practice.hospitalmgmt.Entity.enums.BloodGroup;
import com.practice.hospitalmgmt.Entity.enums.Gender;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(
        name = "patient",
        uniqueConstraints = {
                @UniqueConstraint(name="email_constraint" ,columnNames = {"email"}),
                @UniqueConstraint(name="phone_constraint", columnNames = {"phoneNo"})},
        indexes = {
                @Index(name = "email_phone_idx", columnList = "email, phoneNo")
        }
)
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Length(min = 2, max = 100)
    private String firstName;

    @Length(min = 2, max = 100)
    private String lastName;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    private BloodGroup bloodGroup;

    @Pattern(regexp = "^(\\+91)?[6-9]\\d{9}$", message = "Invalid mobile number")
    private String phoneNo;

    @Email
    private String email;

    @OneToOne    //Owner side
    private Insurance insurance;

    @OneToMany(mappedBy = "patient")
    private List<Appointment> appointments = new ArrayList<>();
}

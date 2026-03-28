package com.practice.hospitalmgmt.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(
        name = "insurance",
        uniqueConstraints = {
                @UniqueConstraint(name="email_constraint" ,columnNames = {"email"}),
                @UniqueConstraint(name="phone_constraint", columnNames = {"phoneNo"})},
        indexes = {
                @Index(name = "email_phone_idx", columnList = "email, phoneNo")
        }
)
public class Insurance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Length(min = 2, max = 50, message = "Name should be between 2 to 50 letters.")
    private String insuranceProvider;

    @Length(min = 2, max = 50, message = "Name should be between 2 to 50 letters.")
    private String insuranceName;

    @Length(min = 2, max = 50, message = "Type should be between 2 to 50 letters.")
    private String insuranceType;

    private BigDecimal insuranceAmount;

    @Pattern(regexp = "^(\\+91)?[6-9]\\d{9}$", message = "Invalid mobile number")
    private String phoneNo;

    private String email;

    @PastOrPresent(message = "Insurance creation should be in past or current date")
    private LocalDateTime createTime;

    @Future(message = "Insurance Expiry should be in Future date")
    private LocalDateTime validTill;

    @OneToOne(mappedBy = "insurance") //This is because this is inverse side
    private Patient patient;
}

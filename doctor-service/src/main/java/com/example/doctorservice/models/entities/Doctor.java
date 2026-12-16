package com.example.doctorservice.models.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "doctors")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "specialization")
    private String specialization;

    @Column(name = "experienceYears")
    private Integer experienceYears;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "status")
    private Boolean status;
}

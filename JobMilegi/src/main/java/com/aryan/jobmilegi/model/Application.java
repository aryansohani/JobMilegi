package com.aryan.jobmilegi.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "applications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String applicantName;

    private String email;

    private String skills;

    private int experience;

    private String resume;

    private String status;

    private Long jobId; // IMPORTANT (no relation)
}
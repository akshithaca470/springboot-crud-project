package com.learnwithiftekar.spring_boot_rest_api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Table(name="Employee")
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;
        private String name;
        private String designation;

    }


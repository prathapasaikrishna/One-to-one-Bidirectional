package com.jdbc.entity;

import com.jdbc.enums.Gender;
import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false,name = "First_Name")
    private String first_name;

    @Column(nullable = false,name = "Last_Name")
    private String last_name;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false,name = "Gender")
    private Gender gender;

    @Column(nullable = false,name = "City")
    private String city;

    @Column(nullable = false,name = "State")
    private String state;

    @Column(nullable = false,name = "Mobile_Number",length = 10,unique = true)
    private String mobile_number;

    @Column(nullable = false,name = "Email",unique = true)
    private String email;

    @OneToOne(cascade = CascadeType.ALL,optional = false,orphanRemoval = true)
    @JoinColumn(name = "Course_ID",referencedColumnName = "courseId",nullable = false,unique = true)
    private Course course;
}

package com.jdbc.dto;

import com.jdbc.enums.Gender;
import lombok.Data;


@Data
public class StudentDTO {
    private int id;
    private String first_name;
    private String last_name;
    private Gender gender;
    private String city;
    private String state;
    private String mobile_number;
    private String email;
    private CourseDTO courseDTO;

}

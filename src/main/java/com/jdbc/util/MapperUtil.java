package com.jdbc.util;

import com.jdbc.dto.CourseDTO;
import com.jdbc.dto.StudentDTO;
import com.jdbc.entity.Course;
import com.jdbc.entity.Student;

public class MapperUtil {


    public static StudentDTO convertStudentEntityToDtoStudent(Student student) {

        StudentDTO studentDTO = new StudentDTO();

        studentDTO.setId(student.getId());
        studentDTO.setFirst_name(student.getFirst_name());
        studentDTO.setLast_name(student.getLast_name());
        studentDTO.setGender(student.getGender());
        studentDTO.setCity(student.getCity());
        studentDTO.setState(student.getState());
        studentDTO.setMobile_number(student.getMobile_number());
        studentDTO.setEmail(student.getEmail());

        CourseDTO courseDTO = convertCourseEntityToDto(student.getCourse());

        studentDTO.setCourseDTO(courseDTO);

        return studentDTO;
    }

    public static Student convertStudentDtoToEntityStudent(StudentDTO studentDTO) {

        Student student = new Student();

        student.setFirst_name(studentDTO.getFirst_name());
        student.setLast_name(studentDTO.getLast_name());
        student.setGender(studentDTO.getGender());
        student.setCity(studentDTO.getCity());
        student.setState(studentDTO.getState());
        student.setMobile_number(studentDTO.getMobile_number());
        student.setEmail(studentDTO.getEmail());

        Course course = convertStudentDtoToEntityCourse(studentDTO.getCourseDTO());

        student.setCourse(course);

        return student;
    }

    public static Course convertStudentDtoToEntityCourse(CourseDTO courseDTO) {
        Course course=new Course();
        course.setCourseName(courseDTO.getCourseName());
        course.setEnrollmentDate(courseDTO.getEnrollmentDate());
        course.setCourseType(courseDTO.getCourseType());
        course.setGrade(courseDTO.getGrade());
        return course;
    }
    public static CourseDTO convertCourseEntityToDto(Course course){

        CourseDTO courseDTO = new CourseDTO();

        courseDTO.setCourseName(course.getCourseName());
        courseDTO.setEnrollmentDate(course.getEnrollmentDate());
        courseDTO.setCourseType(course.getCourseType());
        courseDTO.setGrade(course.getGrade());

        return courseDTO;
    }

}

package com.jdbc.util;

import com.jdbc.dto.CourseDTO;
import com.jdbc.dto.StudentDTO;
import com.jdbc.entity.Student;
import com.jdbc.enums.CourseType;
import com.jdbc.enums.Gender;
import com.jdbc.enums.Grade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Scanner;

public class InputUtil {
    public static int menuOption(Scanner sc) {

        System.out.println("1.Add Student ");
        System.out.println("2.Find Student");
        System.out.println("3.Update Course");
        System.out.println("4.Delete Student");

        System.out.println("Enter Your Choice : ");
        int option = sc.nextInt();
        if(option==1 || option==2 || option ==3 || option ==4){
            return option;
        }else {
            return menuOption(sc);
        }
    }

    public static boolean Tocontinue(Scanner sc ){
        System.out.println("Want to Continue ?");
        char c= sc .next().toUpperCase().charAt(0);
        return 'Y'==c;
    }

    public static StudentDTO saveStudent(Scanner sc) {
        StudentDTO studentDTO= new StudentDTO();
        System.out.println("Enter FirstName : ");
        String first_name = sc.next();
        System.out.println("Enter LastName : ");
        String last_name = sc.next();
        System.out.println("Enter Gender : " + Arrays.asList(Gender.values()));
        String gender = sc.next().toUpperCase();
        System.out.println("Enter City : ");
        String city = sc.next();
        System.out.println("Enter State : ");
        String state = sc.next();
        System.out.println("Enter mobile number : ");
        String mobile_number = sc .next();
        System.out.println("Enter Email ID : ");
        String email = sc.next();

        try{
            studentDTO.setFirst_name(first_name);
            studentDTO.setLast_name(last_name);
            studentDTO.setGender(Gender.valueOf(gender));
            studentDTO.setCity(city);
            studentDTO.setState(state);
            studentDTO.setMobile_number(mobile_number);
            studentDTO.setEmail(email);
            return studentDTO;
        }catch (Exception e){
            System.out.println(e.getMessage());
            return saveStudent(sc);
        }
    }

    public static CourseDTO saveCourse(Scanner sc) {

        CourseDTO courseDTO=new CourseDTO();
        System.out.println("Enter course name of student:");
        String course_name=sc.next();
        System.out.println("Enter enrollment date of student (dd-MM-yyyy):");
        String enrollment_date=sc.next();
        System.out.println("Enter course type of student:" + Arrays.asList(CourseType.values()));
        String course_type= sc.next().toUpperCase();
        System.out.println("Enter grade of student:" + Arrays.asList(Grade.values()));
        String grade= sc.next().toUpperCase();
        try{
            courseDTO.setCourseName(course_name);
            courseDTO.setEnrollmentDate(convertStringToDate(enrollment_date));
            courseDTO.setCourseType(CourseType.valueOf(course_type));
            courseDTO.setGrade(Grade.valueOf(grade));
            return courseDTO;
        }catch (Exception e){
            System.out.println(e.getMessage());
            return saveCourse(sc);
        }

    }
    public static LocalDate convertStringToDate(String stringDate) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return LocalDate.parse(stringDate, format);
    }

    public static int acceptIdToOperate(Scanner sc) {
        System.out.print("Enter ID of student : ");
        return sc.nextInt();
    }


    public static String acceptStudentDetailsToUpdate(Scanner sc) {
        System.out.println("Enter Name of Course to Update :");
        return sc.next();
    }
}

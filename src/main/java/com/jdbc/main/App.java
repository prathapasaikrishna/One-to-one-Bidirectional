package com.jdbc.main;

import com.jdbc.dto.CourseDTO;
import com.jdbc.dto.StudentDTO;
import com.jdbc.service.CourseService;
import com.jdbc.service.StudentService;
import com.jdbc.service.impl.CourseServiceImpl;
import com.jdbc.service.impl.StudentServiceImpl;
import com.jdbc.util.InputUtil;

import java.sql.SQLException;
import java.util.Scanner;

public class App {
    public static void main(String []args) {
        App app = new App();
        app.code();
    }

    void code(){
        StudentService studentService = new StudentServiceImpl();
        CourseService courseService=new CourseServiceImpl();
        try (Scanner sc = new Scanner(System.in)){
            do{
                int choice = InputUtil.menuOption(sc);

                switch (choice) {
                    case 1:
                        StudentDTO studentDTO = InputUtil.saveStudent(sc);
                        CourseDTO courseDTO=InputUtil.saveCourse(sc);
                        studentDTO.setCourseDTO(courseDTO);
                        studentService.saveStudent(studentDTO);
                        System.out.println("Student and Course Added Successfully !!!");
                        break;
                   case 2:
                        int studentid=InputUtil.acceptIdToOperate(sc);
                        studentDTO=studentService.findStudent(studentid);
                        System.out.println(studentDTO);
                        break;
                    case 3:
                        studentid=InputUtil.acceptIdToOperate(sc);
                        String course_name=InputUtil.acceptStudentDetailsToUpdate(sc);
                        studentService.updateCourseDetail(studentid,course_name);
                        System.out.println("Course name updated successfully!!!");
                        break;
                    case 4:
                        studentid=InputUtil.acceptIdToOperate(sc);
                        studentService.deleteStudent(studentid);
                        System.out.println("Student details deleted successfully!!!");
                        break;

                    default:
                        System.out.println("Invalid Option");
                }

            }while (InputUtil.Tocontinue(sc));
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}

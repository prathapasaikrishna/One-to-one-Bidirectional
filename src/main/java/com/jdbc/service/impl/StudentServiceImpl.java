package com.jdbc.service.impl;

import com.jdbc.dto.StudentDTO;
import com.jdbc.entity.Student;
import com.jdbc.exceptions.DuplicateStudentException;
import com.jdbc.exceptions.StudentNotFoundException;
import com.jdbc.repository.StudentRepository;
import com.jdbc.repository.impl.StudentRepositoryImpl;
import com.jdbc.service.StudentService;
import com.jdbc.util.MapperUtil;

import java.util.Objects;

public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public void deleteStudent(int studentid) {
        Student student=studentRepository.findStudent(studentid);
        if(Objects.isNull(student)){
            throw new StudentNotFoundException("Owner Not Found");
        }
        studentRepository.deleteStudent(studentid);
    }

    public StudentServiceImpl() {
        this.studentRepository = new StudentRepositoryImpl();
    }
    @Override
    public void saveStudent(StudentDTO studentDTO) {
        Student student=studentRepository.findStudent(studentDTO.getId());
        if(Objects.nonNull(student)){
            throw new DuplicateStudentException("Owner already exists");
        }
        studentRepository.saveStudent(MapperUtil.convertStudentDtoToEntityStudent(studentDTO));

    }

    @Override
    public StudentDTO findStudent(int studentid) {
        Student student=studentRepository.findStudent(studentid);
        if(Objects.isNull(student)){
            throw new StudentNotFoundException("Owner not found");
        }
        return MapperUtil.convertStudentEntityToDtoStudent(student);

    }

    @Override
    public void updateCourseDetail(int studentid, String courseName) {
        Student student=studentRepository.findStudent(studentid);
        if(Objects.isNull(student)){
            throw new StudentNotFoundException("Owner not found");
        }
        studentRepository.updateCourseDetails(studentid,courseName);
    }
}

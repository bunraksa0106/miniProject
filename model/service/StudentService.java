package model.service;

import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.entities.Student;

import java.util.List;

public interface StudentService {

    StudentResponseDto createStudent(StudentRequestDto requestDto);

    List<StudentResponseDto> getAllStudents();

    List<StudentResponseDto> getAllStudents(int offset, int limit);

    int count();

    StudentResponseDto updateById(Long id, Student student);

    StudentResponseDto getById(Long id);

    boolean deleteById(Long id);



}

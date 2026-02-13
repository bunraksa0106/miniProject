package model.service;

import exception.StudentException;
import mapper.StudentMapper;
import model.dao.StudentDao;
import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.entities.Student;

import java.time.LocalDate;
import java.util.List;

public class StudentServiceImpl implements StudentService{

    private final StudentDao dao;
    private final StudentMapper mapper;

    public StudentServiceImpl(StudentDao dao, StudentMapper mapper) {
        this.dao = dao;
        this.mapper = mapper;
    }

    @Override
    public StudentResponseDto createStudent(StudentRequestDto requestDto) {

        if (requestDto.dateOfBirth().isAfter(LocalDate.now().minusYears(4))) {
            throw new StudentException("Student hasn't born yet");
        }


        Student student = mapper.fromStudentRequestDto(requestDto);
        Student saveStudent = dao.save(student);
        return mapper.toStudentResponse(saveStudent);
    }

    @Override
    public List<StudentResponseDto> getAllStudents() {
        return dao.getAll().stream()
                .map(mapper::toStudentResponse)
                .toList();
    }

    @Override
    public List<StudentResponseDto> getAllStudents(int offset, int limit) {
        return dao.getAll(offset, limit).stream()
                .map(mapper::toStudentResponse)
                .toList();
    }

    @Override
    public int count() {
        return dao.getAll().size();
    }


    @Override
    public StudentResponseDto updateById(Long id, Student student) {

        if (student.getDateOfBirth().isAfter(LocalDate.now().minusYears(4))) {
            throw new StudentException("Student hasn't born yet");
        }

        Student updated = dao.updateById(id, student);

        if (updated == null) {
            throw new StudentException("Student ID not found!");
        }

        return mapper.toStudentResponse(updated);
    }

    @Override
    public StudentResponseDto getById(Long id) {
        Student student = dao.getById(id);

        if (student == null) {
            throw new StudentException("Student ID not found!");
        }

        return mapper.toStudentResponse(student);
    }

    @Override
    public boolean deleteById(Long id) {
        return dao.removeById(id);
    }


}

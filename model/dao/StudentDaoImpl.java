package model.dao;

import db.StudentDb;
import model.entities.Student;

import java.util.List;

public class StudentDaoImpl implements StudentDao{

    private final StudentDb studentDb;

    public StudentDaoImpl (StudentDb studentDb) {
        this.studentDb = studentDb;
    }

    @Override
    public Student save(Student student) {
        studentDb.getStudentList().add(student);

        return student;
    }

    @Override
    public List<Student> getAll() {
        return studentDb.getStudentList();
    }

    @Override
    public List<Student> getAll(int offset, int limit) {
        List<Student> list = studentDb.getStudentList();

        if (list.isEmpty()) return List.of();
        if (offset < 0) offset = 0;
        if (limit <= 0) limit = 5;

        int start = Math.min(offset, list.size());
        int end = Math.min(offset + limit, list.size());

        return list.subList(start, end);
    }

    @Override
    public Student updateById(Long id, Student student) {
        for (Student s : studentDb.getStudentList()){
            if(s.getId().equals(id)) {
                s.setFullName(student.getFullName());
                s.setGender(student.getGender());
                s.setDateOfBirth(student.getDateOfBirth());

                return s;
            }
        }
        return null;
    }

    @Override
    public Student getById(Long id) {
        for (Student s : studentDb.getStudentList()){
            if (s.getId().equals(id)){
                return s;
            }
        }
        return null;
    }


    @Override
    public boolean removeById(Long id) {
        return studentDb.getStudentList()
                .removeIf(
                        student -> student.getId().equals(id)
                );
    }
}

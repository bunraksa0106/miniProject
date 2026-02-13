package model.dao;

import model.entities.Student;

import java.util.List;

public interface StudentDao {

    Student save(Student student);

    List<Student> getAll();


    List<Student> getAll(int offset, int limit);

    Student updateById(Long id, Student student);


    Student getById(Long id);
    boolean removeById(Long id);
}

package db;

import model.entities.Student;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class StudentDb {

    private final  List<Student> studentList;

    public StudentDb() {
        studentList = new ArrayList<>() {{
            add(new Student(
                    "AhLok", Student.Gender.MALE, LocalDate.now().minusYears(88)
            ));
            add(new Student(
                    "MeSa", Student.Gender.MALE, LocalDate.of(2000, 10, 12)
            ));
            add(new Student(
                    "Channa", Student.Gender.FEMALE, LocalDate.of(1994, 9, 4)
            ));
            add(new Student(
                    "tra", Student.Gender.MALE, LocalDate.now().minusYears(22)
            ));
            add(new Student(
                    "Chantha", Student.Gender.FEMALE, LocalDate.of(2005, 7, 9)
            ));
            add(new Student(
                    "Vannak", Student.Gender.MALE, LocalDate.of(2003, 12, 1)
            ));
            add(new Student(
                    "Malis", Student.Gender.FEMALE, LocalDate.now().minusYears(19)
            ));
            add(new Student(
                    "Rithy", Student.Gender.MALE, LocalDate.of(2002, 5, 20)
            ));
            add(new Student(
                    "Sreyleak", Student.Gender.FEMALE, LocalDate.of(2006, 1, 30)
            ));
            add(new Student(
                    "Kosal", Student.Gender.MALE, LocalDate.now().minusYears(23)
            ));
            add(new Student(
                    "Nary", Student.Gender.FEMALE, LocalDate.of(2004, 10, 5)
            ));
            add(new Student(
                    "Visal", Student.Gender.MALE, LocalDate.of(2001, 8, 18)
            ));
        }};

    }

    public List<Student> getStudentList() {
        return studentList;
    }
}

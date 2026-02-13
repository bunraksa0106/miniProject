package view;

import exception.StudentException;
import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.entities.Student;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class StudentView {

    private final static Scanner scanner = new Scanner(System.in);

    public StudentRequestDto displayStudentCreateDto(){
        System.out.print("[+] Enter Full Name: ");
        String fullName = scanner.nextLine().trim();

        System.out.print("[+] Enter Gender: ");
        String gender = scanner.nextLine();

        System.out.print("[+] Enter Date of Birth(Format yyy-MM-dd): ");
        String dob = scanner.nextLine();
        String[] parts = dob.split("-");
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);

        LocalDate dateOfBirth = LocalDate.of(year, month, day);


        return  new StudentRequestDto(
                fullName, gender, dateOfBirth
        );
    }

    public Student displayStudentUpdateEntity() {
        System.out.print("[+] Enter New Full Name: ");
        String fullName = scanner.nextLine();

        System.out.print("[+] Enter New Gender (MALE/FEMALE): ");
        String gender = scanner.nextLine();

        System.out.print("[+] Enter New Date of Birth (yyyy-MM-dd): ");
        String dob = scanner.nextLine();

        String[] parts = dob.split("-");
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);

        LocalDate dateOfBirth = LocalDate.of(year, month, day);

        Student student = new Student();
        student.setFullName(fullName);
        student.setGender(Student.Gender.valueOf(gender.toUpperCase()));
        student.setDateOfBirth(dateOfBirth);

        return student;
    }

    public void displaySingleStudent(StudentResponseDto responseDto) {
        Table table = new Table(
                4, BorderStyle.CLASSIC
        );
        table.addCell("Student Information",
                new CellStyle(CellStyle.HorizontalAlign.center),  4);
        table.addCell("ID");
        table.addCell(responseDto.id().toString(), 3);
        table.addCell("Full Name");
        table.addCell(responseDto.fullName(), 3);
        table.addCell("Gender");
        table.addCell(responseDto.gender(), 3);
        table.addCell("Date of Birth");
        table.addCell(responseDto.dateOfBirth().toString(), 3);

        System.out.println(table.render());
    }

    public void displayStudentList(List<StudentResponseDto> students) {
        Table table = new Table(
                4, BorderStyle.CLASSIC
        );
        String[] columns = {"ID", "FullName", "Gender", "Date of Birth"};
        for (String column : columns) {
            table.addCell(column);
        }

        students.forEach(student ->{
            table.addCell(student.id().toString());
            table.addCell(student.fullName());
            table.addCell(student.gender());
            table.addCell(student.dateOfBirth().toString());

        });

        System.out.println(table.render());



    }

    public Long showIdInput() {
        try {
            System.out.print("Enter ID: ");
            return Long.parseLong(scanner.nextLine());
        } catch (NumberFormatException e){
            throw new StudentException("Id must be a number!");
        }
    }

    public int ShowAndGetOption() {
        System.out.println("""
                1. Create
                2. Show All Students
                3. Update Student
                4. Find Student by ID
                5. Delete Student
                0. Exit
                """);
        System.out.print("Choose an option: ");

        return Integer.parseInt(scanner.nextLine());
    }

    public int askPageSize() {
        System.out.print("Enter page size: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public String paginationChoice(int page, int totalPages, int totalStudents) {
        System.out.println("""
                1. Next page
                2. Previous page
                3. Back to menu
                """);
        System.out.printf("Page %d/%d | Total: %d students%n", page, totalPages, totalStudents);
        System.out.print("Choose: ");
        return scanner.nextLine().trim().toLowerCase();
    }


}
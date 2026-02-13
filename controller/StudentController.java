package controller;

import exception.StudentException;
import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.entities.Student;
import model.service.StudentService;
import view.StudentView;

import java.util.List;
import java.util.Scanner;

public class StudentController {

    private final StudentView view;
    private final StudentService service;

    public StudentController(StudentView view, StudentService service) {
        this.view = view;
        this.service = service;
    }

    public void create() {
        try {
            StudentRequestDto request = view.displayStudentCreateDto();

            StudentResponseDto response = service.createStudent(request);

            System.out.println("Create successfully!");

            view.displaySingleStudent(response);
        } catch (StudentException e) {
            System.out.println(e.getMessage());
        }

    }

    public void showAll() {
        try {
            int pageSize = view.askPageSize();
            if (pageSize <= 0) pageSize = 5;

            int page = 1;

            while (true) {
                int total = service.count();
                int totalPages = (int) Math.ceil(total / (double) pageSize);
                if (totalPages == 0) totalPages = 1;

                int offset = (page - 1) * pageSize;

                List<StudentResponseDto> students = service.getAllStudents(offset, pageSize);
                view.displayStudentList(students);

                String choice = view.paginationChoice(page, totalPages, total);


                if (choice.equals("1")) return;

                if (choice.equals("2")) {
                    if (page < totalPages) page++;
                    else System.out.println("No more pages!");
                } else if (choice.equals("3")) {
                    if (page > 1) page--;
                    else System.out.println("Already at first page!");
                } else {
                    System.out.println("Invalid choice!");
                }
            }
        } catch (StudentException e) {
            System.out.println(e.getMessage());
        }
    }




    public void update() {
        try {
            Long id = view.showIdInput();
            Student student = view.displayStudentUpdateEntity();

            StudentResponseDto response = service.updateById(id, student);

            System.out.println("Updated successfully!");
            view.displaySingleStudent(response);

        } catch (StudentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void getById() {
        try {
            Long id = view.showIdInput();
            StudentResponseDto response = service.getById(id);

            view.displaySingleStudent(response);
        } catch (StudentException e) {
            System.out.println(e.getMessage());
        }
    }



    public void delete() {

        Long id = view.showIdInput();

        if (service.deleteById(id)) {
            System.out.println("Removed successfully!");
        }else {
            System.out.println("Failed to remove");
        }
    }



    public void run() {
        while (true) {
            int option = view.ShowAndGetOption();

            switch (option) {
                case 1 -> create();
                case 2 -> showAll();
                case 3 -> update();
                case 4 -> getById();
                case 5 -> delete();
                case 0 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("[!] Invalid option. Please try again.");
            }
        }
    }
}
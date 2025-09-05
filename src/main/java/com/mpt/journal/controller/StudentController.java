package com.mpt.journal.controller;

import com.mpt.journal.model.StudentModel;
import com.mpt.journal.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


//Основная бизнес-логика нашего проекта
@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public String getAllStudents(Model model,
                                @RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                @RequestParam(required = false) String search,
                                @RequestParam(required = false) String searchType) {
        
        List<StudentModel> students;
        
        if (search != null && !search.trim().isEmpty() && searchType != null) {
            switch (searchType) {
                case "name":
                    students = studentService.findStudentsByName(search);
                    break;
                case "lastName":
                    students = studentService.findStudentsByLastName(search);
                    break;
                case "firstName":
                    students = studentService.findStudentsByFirstName(search);
                    break;
                default:
                    students = studentService.findAllStudent();
            }
        } else {
            students = studentService.findStudentsWithPagination(page, size);
        }
        
        long totalCount = studentService.getTotalStudentsCount();
        int totalPages = (int) Math.ceil((double) totalCount / size);
        
        model.addAttribute("students", students);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("search", search);
        model.addAttribute("searchType", searchType);
        
        return "studentList";
    }

    @PostMapping("/students/add")
    public String addStudent(@RequestParam String name,
                             @RequestParam String lastName,
                             @RequestParam String firstName) {
        StudentModel newStudent = new StudentModel(0, name, lastName, firstName, ""); // тут мы получаем данные с главных полей, id задается автоматически из нашего репозитория
        studentService.addStudent(newStudent); // добавление студента в оперативную память(после перезапуска проекта, все данные стираются)
        return "redirect:/students"; // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }

    @PostMapping("/students/update")
    public String updateStudent(@RequestParam int id,
                                @RequestParam String name,
                                @RequestParam String lastName,
                                @RequestParam String firstName) {
        StudentModel updatedStudent = new StudentModel(id, name, lastName, firstName, ""); // Получаем новые данные из полей для обновления
        studentService.updateStudent(updatedStudent); // Ссылаемся на наш сервис для обновления по id
        return "redirect:/students"; // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }

    @PostMapping("/students/delete")
    public String deleteStudent(@RequestParam int id) {
        studentService.deleteStudent(id); // Физическое удаление
        return "redirect:/students";
    }

    @PostMapping("/students/logical-delete")
    public String logicalDeleteStudent(@RequestParam int id) {
        studentService.logicalDeleteStudent(id); // Логическое удаление
        return "redirect:/students";
    }

    @PostMapping("/students/bulk-delete")
    public String bulkDeleteStudents(@RequestParam String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        studentService.logicalDeleteStudents(idList); // Множественное логическое удаление
        return "redirect:/students";
    }

    @PostMapping("/students/bulk-physical-delete")
    public String bulkPhysicalDeleteStudents(@RequestParam String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        for (Integer id : idList) {
            studentService.deleteStudent(id); // Множественное физическое удаление
        }
        return "redirect:/students";
    }
}

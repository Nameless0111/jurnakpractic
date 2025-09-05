package com.mpt.journal.repository;

import com.mpt.journal.model.StudentModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Repository

//Репозиторий отвечает за хранение и управление данными студентов в памяти. Он предоставляет методы для выполнения операций(обычные CRUD действия с данными)
public class InMemoryStudentRepository {
    private List<StudentModel> students = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(1); // Генерация уникального ID

    public StudentModel addStudent(StudentModel student) {
        student.setId(idCounter.getAndIncrement()); // Установка уникального ID
        students.add(student);
        return student;
    }

    public StudentModel updateStudent(StudentModel student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == student.getId()) {
                students.set(i, student);
                return student;
            }
        }
        return null; // Студент не найден
    }

    public void deleteStudent(int id) {
        students.removeIf(student -> student.getId() == id);
    }

    public void logicalDeleteStudent(int id) {
        students.stream()
                .filter(student -> student.getId() == id)
                .findFirst()
                .ifPresent(student -> student.setDeleted(true));
    }

    public void logicalDeleteStudents(List<Integer> ids) {
        students.stream()
                .filter(student -> ids.contains(student.getId()))
                .forEach(student -> student.setDeleted(true));
    }

    public List<StudentModel> findAllStudents() {
        return students.stream()
                .filter(student -> !student.isDeleted())
                .collect(Collectors.toList());
    }

    public List<StudentModel> findAllStudentsWithDeleted() {
        return new ArrayList<>(students);
    }

    public StudentModel findStudentById(int id) {
        return students.stream()
                .filter(student -> student.getId() == id && !student.isDeleted())
                .findFirst()
                .orElse(null);
    }

    public List<StudentModel> findStudentsByName(String name) {
        return students.stream()
                .filter(student -> student.getName().toLowerCase().contains(name.toLowerCase()) && !student.isDeleted())
                .collect(Collectors.toList());
    }

    public List<StudentModel> findStudentsByLastName(String lastName) {
        return students.stream()
                .filter(student -> student.getLastName().toLowerCase().contains(lastName.toLowerCase()) && !student.isDeleted())
                .collect(Collectors.toList());
    }

    public List<StudentModel> findStudentsByFirstName(String firstName) {
        return students.stream()
                .filter(student -> student.getFirstName().toLowerCase().contains(firstName.toLowerCase()) && !student.isDeleted())
                .collect(Collectors.toList());
    }


    public List<StudentModel> findStudentsWithPagination(int page, int size) {
        List<StudentModel> activeStudents = findAllStudents();
        int startIndex = page * size;
        int endIndex = Math.min(startIndex + size, activeStudents.size());
        
        if (startIndex >= activeStudents.size()) {
            return new ArrayList<>();
        }
        
        return activeStudents.subList(startIndex, endIndex);
    }

    public long getTotalStudentsCount() {
        return students.stream()
                .filter(student -> !student.isDeleted())
                .count();
    }
}

package com.mpt.journal.service;

import com.mpt.journal.model.StudentModel;

import java.util.List;

public interface StudentService {
    List<StudentModel> findAllStudent();
    StudentModel findStudentById(int id);
    StudentModel addStudent(StudentModel student);
    StudentModel updateStudent(StudentModel student);
    void deleteStudent(int id);
    void logicalDeleteStudent(int id);
    void logicalDeleteStudents(List<Integer> ids);
    List<StudentModel> findStudentsByName(String name);
    List<StudentModel> findStudentsByLastName(String lastName);
    List<StudentModel> findStudentsByFirstName(String firstName);
    List<StudentModel> findStudentsWithPagination(int page, int size);
    long getTotalStudentsCount();
}

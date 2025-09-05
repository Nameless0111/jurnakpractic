package com.mpt.journal.repository;

import com.mpt.journal.model.GradeModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Repository
public class InMemoryGradeRepository {
    private List<GradeModel> grades = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(1);

    public GradeModel addGrade(GradeModel grade) {
        grade.setId(idCounter.getAndIncrement());
        grades.add(grade);
        return grade;
    }

    public GradeModel updateGrade(GradeModel grade) {
        for (int i = 0; i < grades.size(); i++) {
            if (grades.get(i).getId() == grade.getId()) {
                grades.set(i, grade);
                return grade;
            }
        }
        return null;
    }

    public void deleteGrade(int id) {
        grades.removeIf(grade -> grade.getId() == id);
    }

    public void logicalDeleteGrade(int id) {
        grades.stream()
                .filter(grade -> grade.getId() == id)
                .findFirst()
                .ifPresent(grade -> grade.setDeleted(true));
    }

    public void logicalDeleteGrades(List<Integer> ids) {
        grades.stream()
                .filter(grade -> ids.contains(grade.getId()))
                .forEach(grade -> grade.setDeleted(true));
    }

    public List<GradeModel> findAllGrades() {
        return grades.stream()
                .filter(grade -> !grade.isDeleted())
                .collect(Collectors.toList());
    }

    public List<GradeModel> findAllGradesWithDeleted() {
        return new ArrayList<>(grades);
    }

    public GradeModel findGradeById(int id) {
        return grades.stream()
                .filter(grade -> grade.getId() == id && !grade.isDeleted())
                .findFirst()
                .orElse(null);
    }

    public List<GradeModel> findGradesByStudentId(int studentId) {
        return grades.stream()
                .filter(grade -> grade.getStudentId() == studentId && !grade.isDeleted())
                .collect(Collectors.toList());
    }

    public List<GradeModel> findGradesBySubjectId(int subjectId) {
        return grades.stream()
                .filter(grade -> grade.getSubjectId() == subjectId && !grade.isDeleted())
                .collect(Collectors.toList());
    }

    public List<GradeModel> findGradesByGrade(int grade) {
        return grades.stream()
                .filter(g -> g.getGrade() == grade && !g.isDeleted())
                .collect(Collectors.toList());
    }

    public List<GradeModel> findGradesByDate(String date) {
        return grades.stream()
                .filter(grade -> grade.getDate().equals(date) && !grade.isDeleted())
                .collect(Collectors.toList());
    }
}

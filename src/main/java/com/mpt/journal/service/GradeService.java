package com.mpt.journal.service;

import com.mpt.journal.model.GradeModel;

import java.util.List;

public interface GradeService {
    List<GradeModel> findAllGrades();
    GradeModel findGradeById(int id);
    GradeModel addGrade(GradeModel grade);
    GradeModel updateGrade(GradeModel grade);
    void deleteGrade(int id);
    void logicalDeleteGrade(int id);
    void logicalDeleteGrades(List<Integer> ids);
    List<GradeModel> findGradesByStudentId(int studentId);
    List<GradeModel> findGradesBySubjectId(int subjectId);
    List<GradeModel> findGradesByGrade(int grade);
    List<GradeModel> findGradesByDate(String date);
    List<GradeModel> findGradesWithPagination(int page, int size);
    long getTotalGradesCount();
}

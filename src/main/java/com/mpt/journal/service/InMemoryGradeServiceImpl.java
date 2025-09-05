package com.mpt.journal.service;

import com.mpt.journal.model.GradeModel;
import com.mpt.journal.repository.InMemoryGradeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InMemoryGradeServiceImpl implements GradeService {

    private final InMemoryGradeRepository gradeRepository;

    public InMemoryGradeServiceImpl(InMemoryGradeRepository gradeRepository) {
        this.gradeRepository = gradeRepository;
    }

    @Override
    public List<GradeModel> findAllGrades() {
        return gradeRepository.findAllGrades();
    }

    @Override
    public GradeModel findGradeById(int id) {
        return gradeRepository.findGradeById(id);
    }

    @Override
    public GradeModel addGrade(GradeModel grade) {
        return gradeRepository.addGrade(grade);
    }

    @Override
    public GradeModel updateGrade(GradeModel grade) {
        return gradeRepository.updateGrade(grade);
    }

    @Override
    public void deleteGrade(int id) {
        gradeRepository.deleteGrade(id);
    }

    @Override
    public void logicalDeleteGrade(int id) {
        gradeRepository.logicalDeleteGrade(id);
    }

    @Override
    public void logicalDeleteGrades(List<Integer> ids) {
        gradeRepository.logicalDeleteGrades(ids);
    }

    @Override
    public List<GradeModel> findGradesByStudentId(int studentId) {
        return gradeRepository.findGradesByStudentId(studentId);
    }

    @Override
    public List<GradeModel> findGradesBySubjectId(int subjectId) {
        return gradeRepository.findGradesBySubjectId(subjectId);
    }

    @Override
    public List<GradeModel> findGradesByGrade(int grade) {
        return gradeRepository.findGradesByGrade(grade);
    }

    @Override
    public List<GradeModel> findGradesByDate(String date) {
        return gradeRepository.findGradesByDate(date);
    }

    @Override
    public List<GradeModel> findGradesWithPagination(int page, int size) {
        return gradeRepository.findAllGrades().stream()
                .skip(page * size)
                .limit(size)
                .toList();
    }

    @Override
    public long getTotalGradesCount() {
        return gradeRepository.findAllGrades().size();
    }
}

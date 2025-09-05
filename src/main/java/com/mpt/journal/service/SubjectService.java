package com.mpt.journal.service;

import com.mpt.journal.model.SubjectModel;

import java.util.List;

public interface SubjectService {
    List<SubjectModel> findAllSubjects();
    SubjectModel findSubjectById(int id);
    SubjectModel addSubject(SubjectModel subject);
    SubjectModel updateSubject(SubjectModel subject);
    void deleteSubject(int id);
    void logicalDeleteSubject(int id);
    void logicalDeleteSubjects(List<Integer> ids);
    List<SubjectModel> findSubjectsByName(String name);
    List<SubjectModel> findSubjectsByDescription(String description);
    List<SubjectModel> findSubjectsWithPagination(int page, int size);
    long getTotalSubjectsCount();
}

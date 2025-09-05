package com.mpt.journal.entity;

import com.mpt.journal.model.GradeModel;

public class GradeEntity extends GradeModel {

    public GradeEntity(int id, int studentId, int subjectId, int grade, String date) {
        super(id, studentId, subjectId, grade, date);
    }
}

package com.mpt.journal.controller;

import com.mpt.journal.model.GradeModel;
import com.mpt.journal.model.StudentModel;
import com.mpt.journal.model.SubjectModel;
import com.mpt.journal.service.GradeService;
import com.mpt.journal.service.StudentService;
import com.mpt.journal.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class GradeController {

    @Autowired
    private GradeService gradeService;
    
    @Autowired
    private StudentService studentService;
    
    @Autowired
    private SubjectService subjectService;

    @GetMapping("/grades")
    public String getAllGrades(Model model,
                              @RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "10") int size,
                              @RequestParam(required = false) String search,
                              @RequestParam(required = false) String searchType) {
        
        List<GradeModel> grades;
        
        if (search != null && !search.trim().isEmpty() && searchType != null) {
            try {
                switch (searchType) {
                    case "studentId":
                        grades = gradeService.findGradesByStudentId(Integer.parseInt(search));
                        break;
                    case "subjectId":
                        grades = gradeService.findGradesBySubjectId(Integer.parseInt(search));
                        break;
                    case "grade":
                        grades = gradeService.findGradesByGrade(Integer.parseInt(search));
                        break;
                    case "date":
                        grades = gradeService.findGradesByDate(search);
                        break;
                    default:
                        grades = gradeService.findAllGrades();
                }
            } catch (NumberFormatException e) {
                grades = gradeService.findAllGrades();
            }
        } else {
            grades = gradeService.findGradesWithPagination(page, size);
        }
        
        long totalCount = gradeService.getTotalGradesCount();
        int totalPages = (int) Math.ceil((double) totalCount / size);
        
        model.addAttribute("grades", grades);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("search", search);
        model.addAttribute("searchType", searchType);
        
        return "gradeList";
    }

    @PostMapping("/grades/add")
    public String addGrade(@RequestParam int studentId,
                          @RequestParam int subjectId,
                          @RequestParam int grade,
                          @RequestParam String date) {
        GradeModel newGrade = new GradeModel(0, studentId, subjectId, grade, date);
        gradeService.addGrade(newGrade);
        return "redirect:/grades";
    }

    @PostMapping("/grades/update")
    public String updateGrade(@RequestParam int id,
                             @RequestParam int studentId,
                             @RequestParam int subjectId,
                             @RequestParam int grade,
                             @RequestParam String date) {
        GradeModel updatedGrade = new GradeModel(id, studentId, subjectId, grade, date);
        gradeService.updateGrade(updatedGrade);
        return "redirect:/grades";
    }

    @PostMapping("/grades/delete")
    public String deleteGrade(@RequestParam int id) {
        gradeService.deleteGrade(id);
        return "redirect:/grades";
    }

    @PostMapping("/grades/logical-delete")
    public String logicalDeleteGrade(@RequestParam int id) {
        gradeService.logicalDeleteGrade(id);
        return "redirect:/grades";
    }

    @PostMapping("/grades/bulk-delete")
    public String bulkDeleteGrades(@RequestParam String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        gradeService.logicalDeleteGrades(idList);
        return "redirect:/grades";
    }
}

package com.mpt.journal.controller;

import com.mpt.journal.model.SubjectModel;
import com.mpt.journal.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @GetMapping("/subjects")
    public String getAllSubjects(Model model,
                                @RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                @RequestParam(required = false) String search,
                                @RequestParam(required = false) String searchType) {
        
        List<SubjectModel> subjects;
        
        if (search != null && !search.trim().isEmpty() && searchType != null) {
            switch (searchType) {
                case "name":
                    subjects = subjectService.findSubjectsByName(search);
                    break;
                case "description":
                    subjects = subjectService.findSubjectsByDescription(search);
                    break;
                default:
                    subjects = subjectService.findAllSubjects();
            }
        } else {
            subjects = subjectService.findSubjectsWithPagination(page, size);
        }
        
        long totalCount = subjectService.getTotalSubjectsCount();
        int totalPages = (int) Math.ceil((double) totalCount / size);
        
        model.addAttribute("subjects", subjects);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("search", search);
        model.addAttribute("searchType", searchType);
        
        return "subjectList";
    }

    @PostMapping("/subjects/add")
    public String addSubject(@RequestParam String name,
                            @RequestParam String description) {
        SubjectModel newSubject = new SubjectModel(0, name, description);
        subjectService.addSubject(newSubject);
        return "redirect:/subjects";
    }

    @PostMapping("/subjects/update")
    public String updateSubject(@RequestParam int id,
                               @RequestParam String name,
                               @RequestParam String description) {
        SubjectModel updatedSubject = new SubjectModel(id, name, description);
        subjectService.updateSubject(updatedSubject);
        return "redirect:/subjects";
    }

    @PostMapping("/subjects/delete")
    public String deleteSubject(@RequestParam int id) {
        subjectService.deleteSubject(id);
        return "redirect:/subjects";
    }

    @PostMapping("/subjects/logical-delete")
    public String logicalDeleteSubject(@RequestParam int id) {
        subjectService.logicalDeleteSubject(id);
        return "redirect:/subjects";
    }

    @PostMapping("/subjects/bulk-delete")
    public String bulkDeleteSubjects(@RequestParam String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        subjectService.logicalDeleteSubjects(idList);
        return "redirect:/subjects";
    }
}

package com.day8.IssueTrackerORM.controller;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;  
import com.day8.IssueTrackerORM.domain.Bug;
import com.day8.IssueTrackerORM.service.BugService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/bugs")

public class BugController {
    @Autowired
    private BugService bugService;

    @GetMapping
    public List<Bug> getAllBugs() {
        return bugService.getAllBugs();
    }
    
}

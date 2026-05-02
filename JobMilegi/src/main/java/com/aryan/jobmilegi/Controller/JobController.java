package com.aryan.jobmilegi.Controller;

import com.aryan.jobmilegi.model.Job;
import com.aryan.jobmilegi.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
//@CrossOrigin(origins = "http://localhost:3000")

public class JobController {

    @Autowired
    private JobService jobService;

    // 🔹 Add Job
    @PostMapping("/add")
    public Job addJob(@RequestBody Job job) {
        return jobService.addJob(job);
    }

    // 🔹 Get All Jobs
    @GetMapping("/all")
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    // 🔹 Delete Job
    @DeleteMapping("/delete/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return "Job deleted successfully";
    }

    // 🔹 Search by Title
    @GetMapping("/search/title")
    public List<Job> searchByTitle(@RequestParam String title) {
        return jobService.searchByTitle(title);
    }

    // 🔹 Search by Skills
    @GetMapping("/search/skills")
    public List<Job> searchBySkills(@RequestParam String skills) {
        return jobService.searchBySkills(skills);
    }
}
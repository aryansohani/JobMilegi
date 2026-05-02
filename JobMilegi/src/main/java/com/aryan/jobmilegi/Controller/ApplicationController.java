package com.aryan.jobmilegi.Controller;

import com.aryan.jobmilegi.model.Application;
import com.aryan.jobmilegi.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
//@CrossOrigin(origins = "http://localhost:3000")

public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PostMapping("/apply")
    public Application applyJob(
            @RequestParam("applicantName") String applicantName,
            @RequestParam("email") String email,
            @RequestParam("skills") String skills,
            @RequestParam("experience") int experience,
            @RequestParam("jobId") Long jobId,
            @RequestParam("file") MultipartFile file
    ) {

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        String uploadDir = "uploads/";

        try {
            // ✅ ensure folder exists
            new java.io.File(uploadDir).mkdirs();

            java.nio.file.Path path = java.nio.file.Paths.get(uploadDir + fileName);
            java.nio.file.Files.write(path, file.getBytes());

        } catch (Exception e) {
            throw new RuntimeException("File upload failed: " + e.getMessage());
        }

        Application application = new Application();
        application.setApplicantName(applicantName);
        application.setEmail(email);
        application.setSkills(skills);
        application.setExperience(experience);
        application.setJobId(jobId);
        application.setResume(fileName);
        application.setStatus("APPLIED");

        return applicationService.applyJob(application);
    }

    @GetMapping("/job/{jobId}")
    public List<Application> getApplications(@PathVariable Long jobId) {
        return applicationService.getApplicationsByJob(jobId);
    }

    @PutMapping("/status/{id}")
    public Application updateStatus(@PathVariable Long id,
                                    @RequestParam String status) {
        return applicationService.updateStatus(id, status);
    }
}
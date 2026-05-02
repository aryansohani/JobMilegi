package com.aryan.jobmilegi.service;

import com.aryan.jobmilegi.model.Application;
import com.aryan.jobmilegi.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private EmailService emailService;

    @Override
    public Application applyJob(Application application) {
        application.setStatus("APPLIED");
        return applicationRepository.save(application);
    }

    @Override
    public List<Application> getApplicationsByJob(Long jobId) {
        return applicationRepository.findByJobId(jobId);
    }

    @Override
    public Application updateStatus(Long id, String status) {

        Application app = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        app.setStatus(status);

        // 🔥 SEND EMAIL ONLY WHEN ACCEPTED
        if ("ACCEPTED".equalsIgnoreCase(status)) {

            String subject = "Interview Call 🎉";

            String message = "Hello " + app.getApplicantName() + ",\n\n"
                    + "Congratulations! 🎉\n"
                    + "You have been shortlisted for the interview.\n\n"
                    + "We will contact you with further details.\n\n"
                    + "Best Regards,\n"
                    + "Job Portal Team";

            try {
                System.out.println("==== ACCEPT API ====");
                System.out.println("Email: " + app.getEmail());

                if (app.getEmail() == null || app.getEmail().isEmpty()) {
                    System.out.println("❌ EMAIL IS NULL");
                } else {
                    emailService.sendEmail(app.getEmail(), subject, message);
                    System.out.println("✅ EMAIL SENT SUCCESSFULLY");
                }

            } catch (Exception e) {
                System.out.println("❌ MAIL FAILED: " + e.getMessage());
                e.printStackTrace(); // VERY IMPORTANT
            }
        }

        return applicationRepository.save(app);
    }
}
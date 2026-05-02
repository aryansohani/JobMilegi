package com.aryan.jobmilegi.service;

import com.aryan.jobmilegi.model.Application;
import java.util.List;

public interface ApplicationService {

    Application applyJob(Application application);

    List<Application> getApplicationsByJob(Long jobId);

    Application updateStatus(Long id, String status);
}
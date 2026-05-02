package com.aryan.jobmilegi.service;

import com.aryan.jobmilegi.model.Job;

import java.util.List;

public interface JobService {

    Job addJob(Job job);

    List<Job> getAllJobs();

    void deleteJob(Long id);

    List<Job> searchByTitle(String title);

    List<Job> searchBySkills(String skills);
}
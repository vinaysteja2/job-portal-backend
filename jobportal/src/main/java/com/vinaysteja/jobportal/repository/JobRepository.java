package com.vinaysteja.jobportal.repository;

import com.vinaysteja.jobportal.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}
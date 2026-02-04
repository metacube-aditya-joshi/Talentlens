package com.adityajoshi.TalentLens.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adityajoshi.TalentLens.dto.JobCreateRequest;
import com.adityajoshi.TalentLens.dto.ShortlistRequest;
import com.adityajoshi.TalentLens.response.ApplicantResponse;
import com.adityajoshi.TalentLens.response.ApplicationResponse;
import com.adityajoshi.TalentLens.response.JobRecommendationResponse;
import com.adityajoshi.TalentLens.response.JobResponse;

@RestController
@RequestMapping("/api/v1/")
public class JobController {

	@PostMapping("/recruiter/jobs")
	public ResponseEntity<JobResponse> createJob(@RequestBody JobCreateRequest jobCreateRequest) {
		return ResponseEntity.ok(jobService.createJob(jobCreateRequest));
	}

	@GetMapping("/jobs")
	public ResponseEntity<List<JobResponse>> getAllJobs() {
		return ResponseEntity.ok(jobService.getAllJobs());
	}

	@GetMapping("/jobs/{jobId}")
	public ResponseEntity<JobResponse> getJobById(@PathVariable Long jobId) {
		return ResponseEntity.ok(jobService.getJobById(jobId));
	}

	@GetMapping("/jobs/recommended")
	public ResponseEntity<List<JobRecommendationResponse>> getRecommendedJobs() {
		return ResponseEntity.ok(jobService.getRecommendedJobs());
	}

	@PostMapping("/applications/{jobId}")
	public ResponseEntity<ApplicationResponse> applyToJob(@PathVariable UUID jobId) {
		return ResponseEntity.ok(applicationService.apply(jobId));
	}

	// View My Applications
	@GetMapping("/applications/my")
	public ResponseEntity<List<ApplicationResponse>> myApplications() {
		return ResponseEntity.ok(applicationService.getMyApplications());
	}

	// Withdraw Application
	@DeleteMapping("/applications/{applicationId}")
	public ResponseEntity<Void> withdrawApplication(@PathVariable Long applicationId) {
		applicationService.withdraw(applicationId);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/recruiter/jobs/{jobId}/applicants")
	public ResponseEntity<List<ApplicantResponse>> getApplicants(@PathVariable Long jobId) {
		return ResponseEntity.ok(applicationService.getApplicantsForJob(jobId));
	}

	// Auto-Shortlist
	@PostMapping("/recruiter/jobs/{jobId}/shortlist")
	public ResponseEntity<List<ApplicantResponse>> autoShortlist(@PathVariable Long jobId,
			@RequestBody ShortlistRequest request) {
		return ResponseEntity.ok(applicationService.autoShortlist(jobId, request.getMinScore()));
	}

}
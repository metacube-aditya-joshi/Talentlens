package com.adityajoshi.TalentLens.controller;

import java.io.File;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adityajoshi.TalentLens.dto.ResumeUploadResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/resumes")
@RequiredArgsConstructor
public class ResumeController {

	@PostMapping("/upload")
	public ResponseEntity<ResumeUploadResponse> uploadResume(@RequestBody File resume) {
		return ResponseEntity.ok(resumeService.uploadResume(resume));
	}
}
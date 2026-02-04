package com.adityajoshi.TalentLens.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Application {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	@NotNull
	@Email 
	Long applicationId;
	Long jobId;
	float fitScore;
	String[] aiSummary;
	String status;
}
package com.adityajoshi.TalentLens.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Job {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	Long recruiterId;
	String title;
	String[] description;
	Skill requiredSkills;
	int requiredExp;
	vector embeddings;
}
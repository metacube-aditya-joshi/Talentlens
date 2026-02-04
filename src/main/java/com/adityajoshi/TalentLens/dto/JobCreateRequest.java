package com.adityajoshi.TalentLens.dto;

import com.adityajoshi.TalentLens.model.Skill;

public class JobCreateRequest {
	String title;
	String[] description;
	Skill requiredSkills;
	int requiredExp;
}
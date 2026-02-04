package com.adityajoshi.TalentLens.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JobRecommendationResponse {
	private Long jobId;
	private int fitScore;
	private String aiReason;
}

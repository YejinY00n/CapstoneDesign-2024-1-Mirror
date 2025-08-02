package com.cfs.obd2logger.dto;

import java.time.LocalDateTime;

import lombok.Getter;

@Getter
public class VideoUploadCallbackDto {
	private String deviceId;        // 디바이스 ID
	private String title;           // 파일명
	private String filePath;        // S3 경로
	private LocalDateTime createdDate;
	private LocalDateTime endDate;
}

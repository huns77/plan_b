package com.choongang.univ.job.idea.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CategoryItemDto {
    private int categoryId; // 카테고리 ID (PK)
    private String categoryName; // 카테고리 이름 (ex. 기술, 디자인, 마케팅 등)
    private String imageUrl; // 카테고리 이미지 경로 (예: /job/idea/image/it.png)
    private LocalDateTime createdAt;
    
}

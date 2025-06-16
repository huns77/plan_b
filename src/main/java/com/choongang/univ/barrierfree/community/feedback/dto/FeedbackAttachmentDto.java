package com.choongang.univ.barrierfree.community.feedback.dto;

import lombok.Data;

@Data
public class FeedbackAttachmentDto {
    private int id;
    private int feedbackId;
    private String filePath;
    private String fileName;
}

package com.choongang.univ.job.consult.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CounselJournalDto {
    private int id;
    private int requestId;
    // private int counselRequestId;
    private int recommendLinkCategoryId;
    private String counselSummary;
    private String counselMemo;
    private String urlTitle;
    private String urlDescription;
    private String url;
    private LocalDateTime createdAt;
}

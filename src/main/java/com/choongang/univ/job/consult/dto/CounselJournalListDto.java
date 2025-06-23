package com.choongang.univ.job.consult.dto;

import lombok.Data;

@Data
public class CounselJournalListDto {
    private int id;
    private String counselDate;
    private String studentName;
    private String studentNo;
    private String typeName;
    private String counselMemo;
    private String createdAt;
}

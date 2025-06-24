package com.choongang.univ.job.career.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class JobCareerExternalCompanyDto {
    private int id;
    private int relationId;
    private int industryMiddleSectorId;
    private int companyTypeId;
    private int administratorId;
    private String name;
    private String registrationNumber;
    private String address;
    private String content;
    private int foundedYear;
    private int personCount;
    private String majorBusiness;
    private String link;
    private String managerName;
    private String managerPhone;
    private String managerEmail;
    private String hompageLink;
    private String isDeleted;
    private LocalDateTime createdAt;
}

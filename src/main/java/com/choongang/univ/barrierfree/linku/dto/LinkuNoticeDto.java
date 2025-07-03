package com.choongang.univ.barrierfree.linku.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LinkuNoticeDto {

    private int id;
    private int adminId;
    private String title;
    private String content;
    private int readCount;
    private LocalDateTime createdAt;
    private String filePath;

}

package com.choongang.univ.barrierfree.linku.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LinkuFileNoticeDto {

    private int id;
    private int notcieId;
    private String linkuImages;
    private LocalDateTime createdAt;

}

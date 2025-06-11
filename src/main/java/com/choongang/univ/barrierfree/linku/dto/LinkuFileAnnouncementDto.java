package com.choongang.univ.barrierfree.linku.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LinkuFileAnnouncementDto {

    private int id;
    private int announcementId;
    private String linkuImages;
    private LocalDateTime createdAt;

}

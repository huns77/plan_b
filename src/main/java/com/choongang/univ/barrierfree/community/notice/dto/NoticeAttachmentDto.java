package com.choongang.univ.barrierfree.community.notice.dto;

import lombok.Data;

@Data
public class NoticeAttachmentDto {
    private int id;
    private int noticeId;
    private String filePath;
    private String fileName;
}

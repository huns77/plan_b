package com.choongang.univ.internship.group.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class GroupAdminDto {
    private int id;
    private int groupId;
    private int adminId;
    private LocalDateTime createdAt;
}

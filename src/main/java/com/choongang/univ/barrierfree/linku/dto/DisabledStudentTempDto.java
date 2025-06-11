package com.choongang.univ.barrierfree.linku.dto;

import lombok.Data;

@Data
public class DisabledStudentTempDto {

    private int id;
    private int studentId;
    private String nickname;
    private String email;
    private String phone;
    private String idPhotoIoc;
    private String createdAt;
}

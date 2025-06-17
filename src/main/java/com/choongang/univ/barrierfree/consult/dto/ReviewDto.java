package com.choongang.univ.barrierfree.consult.dto;

import lombok.Data;

@Data
public class ReviewDto {
    private int id;
    private int reservationId;
    private int counselorRating;
    private String content;
}

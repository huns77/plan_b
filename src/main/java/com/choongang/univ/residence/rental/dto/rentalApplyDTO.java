package com.choongang.univ.residence.rental.dto;
import lombok.Data;

@Data
public class rentalApplyDTO {
    private int id;
    private int itemId;
    private int residenceStudentId;
    private int createdAt;
}
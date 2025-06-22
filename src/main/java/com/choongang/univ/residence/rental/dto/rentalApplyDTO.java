package com.choongang.univ.residence.rental.dto;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class rentalApplyDTO {
    private int id;
    private int itemId;
    private int residenceStudentId;
    private LocalDateTime createdAt;
}
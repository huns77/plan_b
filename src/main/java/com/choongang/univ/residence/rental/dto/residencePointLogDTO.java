package com.choongang.univ.residence.rental.dto;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class residencePointLogDTO {
    private int id;
    private int residenceStudentId;
    private int amount;
    private String reason;
    private LocalDateTime createdAt;
}

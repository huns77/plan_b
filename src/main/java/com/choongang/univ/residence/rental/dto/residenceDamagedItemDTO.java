package com.choongang.univ.residence.rental.dto;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class residenceDamagedItemDTO {
    private int id;
    private int applyId;
    private String damagedMemo;
    private String imgLink;
    private int repairPrice;
    private String repairMemo;
    private LocalDateTime createdAt;
}
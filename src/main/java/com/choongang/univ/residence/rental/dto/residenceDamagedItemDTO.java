package com.choongang.univ.residence.rental.dto;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class residenceDamagedItemDTO {
    private int id;
    private int rental_id;
    private String damaged_memo;
    private String img_link;
    private int repair_price;
    private String repair_memo;
    private LocalDateTime repaired_at;
}
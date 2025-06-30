package com.choongang.univ.residence.main.dto.student;

import lombok.Data;

@Data
public class ResidencePaginationParamsDto {
    private int page = 1;
    private int pageSize = 5;

    public int getOffset() {
        return (page - 1) * pageSize;
    }
}
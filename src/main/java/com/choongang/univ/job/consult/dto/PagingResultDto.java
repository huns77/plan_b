package com.choongang.univ.job.consult.dto;

import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class PagingResultDto {
    private List<Map<String, Object>> reservations;
    private int totalPages;
}

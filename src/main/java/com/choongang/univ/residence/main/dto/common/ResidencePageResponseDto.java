package com.choongang.univ.residence.main.dto.common;

import lombok.Data;

import java.util.List;

@Data
public class ResidencePageResponseDto<T> {
    private List<T> content; // 현재 페이지의 데이터 목록
    private int totalCount; // 전체 항목 수
    private int currentPage; // 현재 페이지 번호
    private int pageSize; // 페이지당 항목 수
    private int totalPages; // 전체 페이지 수
    private int startPage; // 페이지네이션 바의 시작 페이지 번호 (예: 1, 11, 21...)
    private int endPage; // 페이지네이션 바의 끝 페이지 번호

    public ResidencePageResponseDto(List<T> content, int totalCount, int currentPage, int pageSize) {
        this.content = content;
        this.totalCount = totalCount;
        this.currentPage = currentPage;
        this.pageSize = pageSize;
        this.totalPages = (int) Math.ceil((double) totalCount / pageSize);

        // 페이지네이션 바 계산 (여기서는 10페이지씩 보여준다고 가정)
        int displayPageNum = 10;
        this.endPage = (int) (Math.ceil(currentPage / (double) displayPageNum) * displayPageNum);
        this.startPage = (this.endPage - displayPageNum) + 1;

        // 마지막 페이지 보정
        if (this.totalPages < this.endPage) {
            this.endPage = this.totalPages;
        }
    }
}
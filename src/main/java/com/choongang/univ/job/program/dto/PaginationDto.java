package com.choongang.univ.job.program.dto;

import lombok.Data;

@Data
public class PaginationDto {

    private int currentPage;     // 현재 페이지 번호
    private int listCount;       // 전체 게시글 수
    private int limit = 8;       // 한 페이지에 보여질 게시글 수 (요구사항: 8개)
    private int pageSize = 10;   // 페이지네이션 바에 보여질 페이지 개수
    private int maxPage;         // 전체 페이지 수 (가장 마지막 페이지)
    private int startPage;       // 현재 페이지네이션 바의 시작 페이지 번호
    private int endPage;         // 현재 페이지네이션 바의 끝 페이지 번호
    private int prevPage;        // 이전 페이지네이션 바의 마지막 페이지 번호
    private int nextPage;        // 다음 페이지네이션 바의 시작 페이지 번호

    // 생성자: 전체 게시글 수와 현재 페이지 번호를 받아 페이징 정보 계산
    // 수정: 생성자 이름을 클래스 이름과 동일하게 PaginationDto로 변경
    public PaginationDto(int currentPage, int listCount) {
        this.currentPage = currentPage;
        this.listCount = listCount;
        calculatePagination(); // 페이징 계산 메서드 호출
    }

    private void calculatePagination() {
        // 1. 전체 페이지 수 계산
        maxPage = (int) Math.ceil((double) listCount / limit);

        // 2. 페이지네이션 바 시작/끝 페이지 계산
        startPage = (currentPage - 1) / pageSize * pageSize + 1;
        endPage = startPage + pageSize - 1;

        // 만약 끝 페이지가 전체 페이지 수보다 크다면, 끝 페이지를 전체 페이지 수로 조정
        if (endPage > maxPage) {
            endPage = maxPage;
        }

        // 3. 이전/다음 페이지네이션 블록의 페이지 번호 계산
        // 이전 블록으로 이동할 페이지 번호 계산
        if (startPage > 1) {
            prevPage = startPage - 1;
        }
        
        // 다음 블록으로 이동할 페이지 번호 계산
        if (endPage < maxPage) {
            nextPage = endPage + 1;
        }
    }
}

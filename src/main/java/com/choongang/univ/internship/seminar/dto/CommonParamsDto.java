
package com.choongang.univ.internship.seminar.dto;

import lombok.Data;

@Data
public class CommonParamsDto {
    private int studentId;

    private int page; //현재 페이지 번호
    private int recordPerPage; //페이지당 출력할 데이터 개수
    private int pageSize; // 화면 하단에 출력할 페이지 개수
    private int limitStart; // limit시작
    private String keyword; //검색키워드
    private String category; //카테고리
    private String keywordType; // 검색유형
}

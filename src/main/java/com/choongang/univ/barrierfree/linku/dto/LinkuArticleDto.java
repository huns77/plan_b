package com.choongang.univ.barrierfree.linku.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LinkuArticleDto {

    private int id; // 게시글 번호
    private int linkuStudentId; // 작성자 학생번호
    private int categoryId; // 카테고리 번호
    private String categoryName; // 카테고리 이름 화면에 출력하기 위해서
    private String title; // 게시글 제목
    private String content; // 게시글 내용
    private int readCount; // 조회수
    private LocalDateTime createdAt; // 생성일시
}

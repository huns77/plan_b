package com.choongang.univ.lifeedu.funding.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LeFundingQnaDto {
    private int id; //Q&A 번호
    private int fundingId; // 펀딩 번호
    private int studentId; // 펀딩 질문작성자 혹은 답변작성자 ID
    private String question; // 질문 내용
    private LocalDateTime createdAt; // 질문내용 생성일
    private boolean isPrivate; // 비밀글
    private String answer; // 답변 내용
    private LocalDateTime answeredAt; // 답변내용 생성일
    private boolean isAnswerDeleted; // 답변 삭제
    private String title;
}

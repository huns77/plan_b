package com.choongang.univ.lifeedu.notice.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.mapper.LeEduStudentSqlMapper;
import com.choongang.univ.lifeedu.notice.dto.LeNoticeCommentDto;
import com.choongang.univ.lifeedu.notice.dto.LeNoticeDto;
import com.choongang.univ.lifeedu.notice.mapper.LeNoticeMapper;
import com.choongang.univ.portal.auth.mapper.MemberAuthSqlMapper;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.StudentDto;

@Service
public class LeNoticeService {

    @Autowired
    private LeNoticeMapper leNoticeMapper;
    // @Autowired
    // private LeEduStudentSqlMapper leEduStudentSqlMapper;
    // @Autowired
    // private MemberAuthSqlMapper memberAuthSqlMapper;

    // 공지사항 작성 -> 관리자만 가능!
    public void writeNotice(LeNoticeDto leNoticeDto) {
        leNoticeMapper.createLeNotice(leNoticeDto);
    }

    // 공지사항 전체 조회 -> 학생,강사,관리자
    public List<Map<String, Object>> getLeNoticeList() {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeNoticeDto> leNoticeDtoList = leNoticeMapper.findAll();
        
        for(LeNoticeDto leNoticeDto : leNoticeDtoList) {
            Map<String, Object> map = new HashMap<>();
            // 학생
            // LeStudentDto leStudentDto = leEduStudentSqlMapper.findStudentById(leNoticeDto.getId());
            // 강사
            // 관리자도 불러와야되나?
            // AdministrationDto administrationDto = memberAuthSqlMapper.findAdmin
            // 그럼 관리자 map.put();
            // 학생 map.put();
            // map.put("leStudentDto", leStudentDto);
            // 강사 map.put();
            map.put("leNoticeDto", leNoticeDto);
            dataList.add(map);
        }
        return dataList;
    }

    // 조회수 증가  학생,관리자,강사 모두 볼 수 있어야됨
    public Map<String, Object> getLeNotice(int id) {

        leNoticeMapper.increaseReadCount(id);

        Map<String, Object> map = new HashMap<>();
        LeNoticeDto leNoticeDto = leNoticeMapper.findLeNoticeById(id);
        // 학생 불러와야지
        // LeStudentDto leStudentDto = leNoticeMapper.
        map.put("leNoticeDto", leNoticeDto);
        // 학생 map.put();
        // map.put("leStudentDto", leStudentDto);
        return map;
    }

    // 공지사항 삭제 -> 관리자
    public void deleteLeNotice(int id) {
        leNoticeMapper.deleteLeNoticeById(id);
    }

    // 공지사항 수정 -> 관리자
    public void updateLeNotice(LeNoticeDto leNoticeDto) {
        leNoticeMapper.updateLeNotice(leNoticeDto);
    }

    // 댓글 작성
    public void writeNoticeComment(LeNoticeCommentDto leNoticeCommentDto) {
        leNoticeMapper.createNoticeComment(leNoticeCommentDto);
    }

    // 댓글 전부 삭제
    public void deleteNoticeCommentEvery(int id) {
        leNoticeMapper.deleteLeNoticeCommentEveryId(id);
    }

    // 댓글 삭제
    public void deleteNoticeComment(int id) {
        leNoticeMapper.deleteLeNoticeById(id);
    }

    // 댓글 수정
    public void updateNoticeComment(LeNoticeCommentDto leNoticeCommentDto) {
        leNoticeMapper.updateLeNoticeComment(leNoticeCommentDto);
    }

}

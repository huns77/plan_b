package com.choongang.univ.internship.group.recruit.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.choongang.univ.internship.group.dto.CommentDto;
import com.choongang.univ.internship.group.dto.GroupDto;
import com.choongang.univ.internship.group.dto.GroupMemberDto;
import com.choongang.univ.internship.group.recruit.mapper.GroupMemberSqlMapper;
import com.choongang.univ.internship.group.recruit.mapper.GroupSqlMapper;
import com.choongang.univ.internship.group.recruit.mapper.GroupStudentSqlMapper;
import com.choongang.univ.internship.group.recruit.mapper.RecruitCommentSqlMapper;
import com.choongang.univ.portal.dto.StudentDto;


@Service
public class GroupServiceImpl {
    
    @Autowired
    private GroupSqlMapper groupSqlMapper;
    @Autowired
    private RecruitCommentSqlMapper recruitCommentMapper;
    @Autowired
    private GroupMemberSqlMapper groupMemberSqlMapper;
    @Autowired
    private GroupStudentSqlMapper groupStudentSqlMapper;
    

    //이름 가져오기
    public String getStudentNameById(int studentId) {
        return groupStudentSqlMapper.findNameById(studentId);
    }

    //페이징용
    public int getTotalCount() {
        return groupSqlMapper.getTotalCount();
    }


    // 모집글 작성

    @Transactional
    public void writeRecruitArticle(GroupDto groupDto) {
        //등록하고
        groupSqlMapper.createRecruitArticle(groupDto);
        //그룹 생성 ㅇㅇ
        int groupId = groupDto.getId();
        //dto
        GroupMemberDto memberDto = new GroupMemberDto();
        //그룹id 지정
        memberDto.setGroupId(groupId);
        //학생 지정
        memberDto.setStudentId(groupDto.getStudentId());
        //해당 학생 리더 지정
        memberDto.setIsLeader("Y");
        //그룹에 넣기
        groupMemberSqlMapper.insertGroupMember(memberDto);

    }

    
    public List<Map<String, Object>> getRecruitArticleListPaging(int offset, int pageSize) {
        List<Map<String, Object>> recruitArticleList = new ArrayList<>();
        List<GroupDto> groupDtoList = groupSqlMapper.findPaging(offset, pageSize);

        for (GroupDto groupDto : groupDtoList) {
            Map<String, Object> map = new HashMap<>();

            int commentCount = groupSqlMapper.showCommentCountAtRecruitList(groupDto.getId());
            StudentDto studentDto = groupSqlMapper.findStudentById(groupDto.getStudentId());
            map.put("studentDto", studentDto);
            map.put("groupDto", groupDto);
            map.put("commentCount", commentCount);
            recruitArticleList.add(map);
        }
        return recruitArticleList;
    }    

    public Map<String,Object> getRecruitArticle(int id) {
        groupSqlMapper.increaseReadCount(id);
        Map<String,Object> map = new HashMap<>();
        GroupDto groupDto = groupSqlMapper.findArticleById(id);
        StudentDto studentDto = (StudentDto)groupSqlMapper.findStudentById(groupDto.getStudentId());
        List<CommentDto> commentDto = recruitCommentMapper.findCommentByIdList(id);
        map.put("groupDto", groupDto);
        map.put("studentDto", studentDto);
        map.put("commentDto" , commentDto);
        return map;
    }

    //모집글 삭제
    public void deleteRecruitArticle(int id) {
        groupSqlMapper.deleteRecruitArticleById(id);
    }

    //모집글 삭제 로직
    public boolean isWriter(int studentId, int groupId) {
        GroupDto groupDto = groupSqlMapper.findArticleById(groupId);
        return groupDto != null && groupDto.getStudentId() == studentId;
    }

    //모집글 수정
    public void updateRecruitArticle(GroupDto groupDto) {
        groupSqlMapper.updateRecruitArticleById(groupDto);
    }


}


package com.choongang.univ.internship.group.internal.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.group.dto.GroupPrivateBoardDto;
import com.choongang.univ.internship.group.dto.GroupPrivateCommentDto;
import com.choongang.univ.internship.group.internal.mapper.InternalBoardSqlMapper;
import com.choongang.univ.internship.group.internal.mapper.InternalCommentSqlMapper;
import com.choongang.univ.internship.group.recruit.mapper.GroupStudentSqlMapper;
import com.choongang.univ.portal.dto.StudentDto;

@Service
public class InternalBoardServiceImpl {
    
    @Autowired
    private GroupStudentSqlMapper groupStudentSqlMapper;
    @Autowired
    private InternalBoardSqlMapper internalBoardSqlMapper;
    @Autowired
    private InternalCommentSqlMapper internalCommentSqlMapper;

        //이름 가져오기
    public String getStudentNameById(int studentId) {
        return groupStudentSqlMapper.findNameById(studentId);
    }

    public List<GroupPrivateBoardDto> getPostsByGroupId(int groupId) {
        return internalBoardSqlMapper.findArticleByGroupId(groupId);
    }

    //글 쓰자
    public void writeGroupArticle(GroupPrivateBoardDto groupPrivateBoardDto) {

        internalBoardSqlMapper.createGroupArticle(groupPrivateBoardDto);
    }

    // 페이징된 게시글 리스트 반환
    public List<Map<String,Object>> getGroupArticleListPaging(int groupId, int offset, int pageSize) {
        List<Map<String,Object>> groupArticleList = new ArrayList<>();
        // 페이징 쿼리로 변경해야 함!
        List<GroupPrivateBoardDto> groupPrivateBoardList = internalBoardSqlMapper.findPagingByGroupId(groupId, offset, pageSize);

        for(GroupPrivateBoardDto groupPrivateBoardDto: groupPrivateBoardList) {
            Map<String,Object> map = new HashMap<>();

            int commentCount = internalBoardSqlMapper.showCommentCountAtGroupList(groupPrivateBoardDto.getId());
            StudentDto studentDto = internalBoardSqlMapper.findStudentById(groupPrivateBoardDto.getStudentId());
            map.put("groupPrivateBoardDto", groupPrivateBoardDto);
            map.put("studentDto", studentDto);
            map.put("commentCount", commentCount);
            groupArticleList.add(map);
        }
        return groupArticleList;               
    }

    // 전체 게시글 개수 반환
    public int getGroupArticleCount(int groupId) {
        return internalBoardSqlMapper.countArticleByGroupId(groupId);
    }
    
    //그룹 게시글 가져오자
    public Map<String,Object> getGroupArticle(int id) {
        internalBoardSqlMapper.increaseReadCount(id);
        Map<String,Object> map = new HashMap<>();
        // 수정: id로 게시글을 조회해야 합니다!
        GroupPrivateBoardDto groupPrivateBoardDto = internalBoardSqlMapper.findArticleById(id);
        StudentDto studentDto = internalBoardSqlMapper.findStudentById(groupPrivateBoardDto.getStudentId());
        List<GroupPrivateCommentDto> commentDto = internalCommentSqlMapper.findCommentByIdList(id);
        map.put("groupPrivateBoardDto", groupPrivateBoardDto);
        map.put("studentDto", studentDto);
        map.put("commentDto", commentDto);
        return map;
    }

    //모집글 삭제
    public void deleteBoardArticle(int id) {
        internalBoardSqlMapper.deleteGroupArticleById(id);
    }
    // 모집글 수정
    public void updateGroupArticle(GroupPrivateBoardDto groupPrivateBoardDto) {
        internalBoardSqlMapper.updateGroupArticleById(groupPrivateBoardDto);
    }

    
    

}

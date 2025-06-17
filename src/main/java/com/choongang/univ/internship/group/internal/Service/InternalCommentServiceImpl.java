package com.choongang.univ.internship.group.internal.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.group.dto.GroupPrivateCommentDto;
import com.choongang.univ.internship.group.internal.mapper.InternalCommentSqlMapper;
import com.choongang.univ.internship.group.recruit.mapper.GroupStudentSqlMapper;
import com.choongang.univ.portal.dto.StudentDto;



@Service
public class InternalCommentServiceImpl {

    @Autowired
    private InternalCommentSqlMapper internalCommentSqlMapper;

    @Autowired
    private GroupStudentSqlMapper groupStudentSqlMapper;

    public void writeComment(GroupPrivateCommentDto groupPrivateCommentDto) {
        internalCommentSqlMapper.createComment(groupPrivateCommentDto);
    }

    public List<Map<String,Object>> getCommentListWithStudent(int groupPrivateBoardId) {
        List<GroupPrivateCommentDto> commentList = internalCommentSqlMapper.findCommentByGroupPrivateBoardId(groupPrivateBoardId);

        List<Map<String,Object>> resultList = new ArrayList<>();

        for(GroupPrivateCommentDto comment: commentList) {
            StudentDto student = groupStudentSqlMapper.getStudentInfoById(comment.getStudentId());
            Map<String,Object> map = new HashMap<>();
            map.put("comment", comment);
            map.put("student", student);
            resultList.add(map);
        }
        return resultList;
    }

    public void deleteComment(int id) {
        internalCommentSqlMapper.deleteCommentById(id);
    }

    public GroupPrivateCommentDto getComment(int id) {
        GroupPrivateCommentDto groupPrivateCommentDto = internalCommentSqlMapper.findCommentById(id);
        return groupPrivateCommentDto;
    }

    public void editComment(GroupPrivateCommentDto groupPrivateCommentDto) {
        internalCommentSqlMapper.editCommentByDto(groupPrivateCommentDto);
    }
    
}

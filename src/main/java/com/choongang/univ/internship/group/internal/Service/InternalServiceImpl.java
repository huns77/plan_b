package com.choongang.univ.internship.group.internal.Service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.group.dto.GroupDto;
import com.choongang.univ.internship.group.internal.mapper.InternalBoardSqlMapper;
import com.choongang.univ.internship.group.recruit.mapper.GroupMemberSqlMapper;
import com.choongang.univ.internship.group.recruit.mapper.GroupSqlMapper;

@Service
public class InternalServiceImpl {

    @Autowired
    private GroupMemberSqlMapper groupMemberSqlMapper;
    @Autowired
    private GroupSqlMapper groupSqlMapper;
    @Autowired
    private InternalBoardSqlMapper internalBoardSqlMapper;

    public List<GroupDto> getMyGroups(int studentId) {
        return groupMemberSqlMapper.findGroupsByStudentId(studentId);
    }

    public boolean isGroupMember(int groupId,int StudentId) {
        return groupMemberSqlMapper.isGroupMember(groupId, StudentId);
    }
    
    public Map<String, Object> getGroupInfo(int groupId) {
        return groupSqlMapper.findGroupInfoById(groupId);
    }

    public List<Map<String, Object>> getGroupMemberList(int groupId) {
        return groupMemberSqlMapper.findMembersByGroupId(groupId);
    }

    public List<Map<String, Object>> getLatestArticleByGroupId(int groupId) {
        return internalBoardSqlMapper.findLatestPostsByGroupId(groupId);
    }
    

    


}

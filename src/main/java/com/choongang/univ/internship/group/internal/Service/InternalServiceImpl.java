package com.choongang.univ.internship.group.internal.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.group.dto.GroupDto;
import com.choongang.univ.internship.group.recruit.mapper.GroupMemberSqlMapper;
import com.choongang.univ.internship.group.recruit.mapper.GroupSqlMapper;

@Service
public class InternalServiceImpl {

    @Autowired
    private GroupMemberSqlMapper groupMemberSqlMapper;

    public List<GroupDto> getMyGroups(int studentId) {
        return groupMemberSqlMapper.findGroupsByStudentId(studentId);
    }

    public boolean isGroupMember(int groupId,int StudentId) {
        return groupMemberSqlMapper.isGroupMember(groupId, StudentId);
    }

}

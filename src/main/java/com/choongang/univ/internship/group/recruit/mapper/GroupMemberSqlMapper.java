package com.choongang.univ.internship.group.recruit.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.group.dto.GroupMemberDto;

@Mapper
public interface GroupMemberSqlMapper {

    public void insertGroupMember(GroupMemberDto groupMemberDto);

    public int countGroupByStudentId(int StudentId);

    public boolean insertGroupMember (int groupId,int studentId);

    public int countMemberInGroup (int groupId);


    
}

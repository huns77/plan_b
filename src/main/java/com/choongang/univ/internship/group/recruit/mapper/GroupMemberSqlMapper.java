package com.choongang.univ.internship.group.recruit.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.group.dto.GroupMemberDto;

@Mapper
public interface GroupMemberSqlMapper {

    public void insertGroupMember(GroupMemberDto groupMemberDto);
}

package com.choongang.univ.internship.group.recruit.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.group.dto.GroupDto;
import com.choongang.univ.internship.group.dto.GroupMemberDto;

@Mapper
public interface GroupMemberSqlMapper {

    // 그룹 멤버 넣어
    public void insertGroupMember(GroupMemberDto groupMemberDto);
    // 그룹 멤버 몇명인지 계산해
    public int countGroupByStudentId(int StudentId);
    // 그룹 멤버야?
    public boolean isGroupMember (@Param ("groupId") int groupId, @Param ("studentId") int studentId);
    // 해당 그룹에 몇명임?
    public int countMemberInGroup (int groupId);

    //그룹 멤버 들어가 있냐?
    public boolean checkGroupMember (@Param ("groupId") int groupId, @Param ("studentId") int studentId);

    // 멤버 지워
    public int removeMember(@Param ("groupId") int groupId, @Param ("studentId") int studentId);

    // 해당 멤버가 어떤 그룹들에 들어가 있음?
    public List<GroupDto> findGroupsByStudentId(int studentId);

    //멤버 가져와
    public List<Map<String, Object>> findMembersByGroupId(int groupId);


}

package com.choongang.univ.internship.group.recruit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.group.dto.GroupDto;
import com.choongang.univ.internship.group.dto.GroupMemberDto;
import com.choongang.univ.internship.group.recruit.mapper.GroupMemberSqlMapper;
import com.choongang.univ.internship.group.recruit.mapper.GroupSqlMapper;

@Service
public class GroupMemberServiceImpl {

    @Autowired
    private GroupMemberSqlMapper groupMemberSqlMapper;

    @Autowired
    private GroupSqlMapper groupSqlMapper;


    //그룹 가입 조건문
    public void joinMemberAtGroup(int groupId, int studentId) {
        int myGroupCount = groupMemberSqlMapper.countGroupByStudentId(studentId);
        
        if (myGroupCount >= 3) {
            throw new RuntimeException("최대 가입 그룹 개수 초과");
        }

        boolean isAlreadyMember = groupMemberSqlMapper.insertGroupMember(groupId,studentId);
        if (isAlreadyMember) {
            throw new RuntimeException("이미 가입한 맴버");
        }
        
        GroupDto group = groupSqlMapper.findArticleById(groupId);
        if(group.getStudentId() == studentId) {
            throw new RuntimeException("자신이 만든 그룹에는 가입 불가");
            // 이거 조건문에 && leader.getIsLeader 해서 or 붙여도 될거 같은데 아니면 애초에 작성자가 아니라 그룹 리더만 지울수 있게 하는거지
        }

        int CheckMaxGroupMember = group.getMaxMember();
        int currentMember = groupMemberSqlMapper.countMemberInGroup(groupId);
        if(currentMember > CheckMaxGroupMember) {
            throw new RuntimeException("정원 초과");
            } 
        
        GroupMemberDto member = new GroupMemberDto();
        member.setGroupId(groupId);
        member.setStudentId(studentId);
        member.setIsLeader("N");
        groupMemberSqlMapper.insertGroupMember(member);

    }

    

}

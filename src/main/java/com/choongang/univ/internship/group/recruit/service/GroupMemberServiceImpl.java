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


    //그룹 가입 조건문 (그룹 가입 갯수가 3개 이상이거나, 이미 가입했거나, 작성자이거나, 정원이 전부 찼거나, 로그인 안했을 경우 가입 불가)
    public void joinMemberAtGroup(int groupId, int studentId) {
        int myGroupCount = groupMemberSqlMapper.countGroupByStudentId(studentId);
        if (myGroupCount >= 3) {
            throw new RuntimeException("최대 가입 그룹 개수 초과");
        }

        boolean isAlreadyMember = groupMemberSqlMapper.isGroupMember(groupId,studentId);
        if (isAlreadyMember) {
            throw new RuntimeException("이미 가입한 멤버");
        }
        
        GroupDto group = groupSqlMapper.findArticleById(groupId);
        if(group.getStudentId() == studentId) {
            throw new RuntimeException("자신이 만든 그룹에는 가입 불가");
            // 이거 조건문에 && leader.getIsLeader 해서 or 붙여도 될거 같은데 아니면 애초에 작성자가 아니라 그룹 리더만 지울수 있게 하는거지
        }

        int CheckMaxGroupMember = group.getMaxMember();
        int currentMember = groupMemberSqlMapper.countMemberInGroup(groupId);
        if(currentMember >= CheckMaxGroupMember) {
            throw new RuntimeException("정원 초과");
            }            
        
        GroupMemberDto member = new GroupMemberDto();
        member.setGroupId(groupId);
        member.setStudentId(studentId);
        member.setIsLeader("N");
        groupMemberSqlMapper.insertGroupMember(member);

    }


    public boolean isGroupMember(int groupId, int studentId) {
        return groupMemberSqlMapper.isGroupMember(groupId, studentId);
    }

    public int countMemberInGroup(int groupId) {
        return groupMemberSqlMapper.countMemberInGroup(groupId);
    }

    public int countGroupByStudentId(int studentId) {
        return groupMemberSqlMapper.countGroupByStudentId(studentId);
    }

    

    // 그룹 탈퇴 조건문(해당 그룹에 가입하지 않았거나, 로그인 안했거나,해당 모집글 작성자일 경우 탈퇴 불가(나중에 작성자 권환 위임 기능 넣으면 바꿔야함))
    public void leaveMemberAtGroup(int groupId, int studentId) {
    
        GroupDto group = groupSqlMapper.findArticleById(groupId);
        if(group.getStudentId() == studentId) {
            throw new RuntimeException("자신이 만든 그룹에는 탈퇴 불가. 모집글 삭제 기능 이용할 것.");
        }
        boolean noGroupMember = groupMemberSqlMapper.checkGroupMember(groupId, studentId);
        if (noGroupMember == false) {
            throw new RuntimeException("가입하지 않은 인원은 탈퇴가 불가능");   
        }

        int deleteCount = groupMemberSqlMapper.removeMember(groupId, studentId); 
        if(deleteCount == 0) {
            throw new RuntimeException("예상치 못한 오류 발생");
        }
    }
    

}

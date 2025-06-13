package com.choongang.univ.internship.isp.admin.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.dto.IspRecruitDto;

@Mapper
public interface IspAdminSqlMapper {

    // 기관목록 가져오기
    public List<InternshipExRelationDto> getExRelationInfoList();

    // 승인대기중인 모집글
    public List<IspRecruitDto> getWaitingRequestsList();

    // 승인 모집글
    public List<IspRecruitDto> getAgreeRequestsList();

    // 반려 모집글
    public List<IspRecruitDto> getExceptRequestsList();

    // 지도교수 선택 및 승인
    public void updateStateAndProfByRecruitId(
        @Param("professorId") int professorId,
        @Param("recruitId") int recruitId
    );

    // 실습모집글 상태변경
    public void changeRecruitState(
        @Param("state") String state,
        @Param("recruitId") int recruitId
    );

    // 실습모집글 승인 변경 시 지도교수 선택
    public void selectProfLeader(
        @Param("professorId") int professorId,
        @Param("recruitId") int recruitId
    );

}

package com.choongang.univ.barrierfree.register.mapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


import com.choongang.univ.barrierfree.register.dto.BfRegisterAskHelperDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityInfoDto;

import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;

import com.choongang.univ.barrierfree.register.dto.BfRegisterHelperMatchingDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterHelperStatusDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterHelperStudentDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterMatchingAfterDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterMatchingCancelDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterMatchingInfoDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterWeekScheduleDto;
import com.choongang.univ.portal.dto.SemesterDto;


@Mapper
public interface BarrierfreeRegisterSqlMapper {

    public void createDisabilityStudent(BfRegisterDisabilityStudentDto disabilityStudentDto);

    public void createDisabilityInfo(BfRegisterDisabilityInfoDto disabilityInfoDto);

    public BfRegisterDisabilityStudentDto findDisabilityStudentByFindStdId(int findStdId);

    public void createAskHelper(BfRegisterAskHelperDto askHelperDto);

    public SemesterDto findNextSemester(LocalDateTime now);

    public BfRegisterAskHelperDto findAskHelperByDsId(@Param("dsId") int dsId, @Param("semesterId") int semesterId);

    public void createHelperStudent(BfRegisterHelperStudentDto helperStudentDto);

    public BfRegisterHelperStudentDto findHelperStudentBySemesterId(@Param("findStdId") int findStdId, @Param("semesterId") int semesterId);

    public List<Map<String, Object>> forDsPageMap(); 

    public List<Map<String, Object>> forDsInfoModalMap(@Param("dsId") int dsId);

    public void deleteDsById(@Param("id") int id);

    public List<Map<String, Object>> forDsMatching();

    public List<Map<String, Object>> forHelperMatching();

    public void createHelperMatching(BfRegisterHelperMatchingDto helperMatchingDto);

    public void createMatchingInfo(BfRegisterMatchingInfoDto matchingInfoDto);

    public boolean findHelperHistory(@Param("findStdId") int findStdId);

    public void changeCurrentStatus(@Param("id") int id);

    public void changeHelperStatus(@Param("id") int id);

    public List<Map<String, Object>> findMatchingList();

    public void changeMatchingCancel(@Param("id") int id);

    public void createMatchingCancel(BfRegisterMatchingCancelDto matchingCancelDto);

    public List<Map<String, Object>> findMatchingCancelList();

    public void changeHelperStop(@Param("id") int id);    

    public Map<String, Object> forDsDetailInfo(@Param("id") int id);

    public Map<String, Object> forHsDetailInfo(@Param("id") int id);

    public Map<String, Object> nowHelperInfo(@Param("id") int id);

    public List<Map<String, Object>> beforeHelperInfoList(@Param("id") int id);

    public Map<String, Object> nowDsInfo(@Param("id") int id);

    public List<Map<String, Object>> beforeDsInfoList(@Param("id") int id);

    public List<Map<String, Object>> blackHelperList();

    public BfRegisterHelperStudentDto findHelperByFindStdId(@Param("findStdId") int findStdId);

    public List<Map<String, Object>> nowHelperList();

    public List<Map<String, Object>> forMatchingModalMap(@Param("id") int id);
    
    public Map<String, Object> forCancelModalMap(@Param("matchingId") int matchingId);

    public BfRegisterHelperMatchingDto findMatchingInfoById(@Param("id") int id);
    
    public void insertWeekSchedule(BfRegisterWeekScheduleDto dto);

    public LocalDate selectSemesterStartDateById(@Param("id") int id);

    public int countWeekSchedulesBySemesterId(@Param("semesterId") int semesterId);

    public List<Map<String, Object>> findHelperStatusByMatchingId(@Param("matchingId") int matchingId);

    public Map<String, Object> findMatchingDetailById(@Param("matchingId") int matchingId);

    public Map<String, Object> forCheckModalMap(@Param("matchingId") int matchingId, @Param("weekId") int weekId);

    public void createPresent(@Param("matchingId") int matchingId, @Param("weekId") int weekId);

    public void changeHelperPresent(BfRegisterHelperStatusDto helperStatusDto);

    public int findMatchingIdByStdId(@Param("findStdId") int findStdId);

    public void insertMatchingAfter(BfRegisterMatchingAfterDto afterDto);

    public int checkMatchingAfterExists(@Param("matchingId") int matchingId);

    public Map<String, Object> forAfterModalMap(@Param("matchingId") int matchingId);

    public LocalDate findSemesterEndDateById(@Param("id") int id);

    public Integer findCurrentSemesterId(LocalDate today);

    public void changeMatchingBySemesterId(@Param("semesterId") int semesterId);

    public void changeHelperStatusBySemesterId(@Param("semesterId") int semesterId);

    public List<Map<String, Object>> forDsPageMapPaging(@Param("offset") int offset, @Param("size") int size, @Param("keyword") String keyword);
    
    public int forDsTotalCount(@Param("keyword") String keyword);

    public List<Map<String, Object>> forDsMatchingPaging(@Param("size") int size, @Param("offset") int offset);

    // 총 개수 조회
    public int forDsMatchingTotalCount();

    // 페이징된 리스트 조회
    public List<Map<String, Object>> forHelperMatchingPaging(@Param("size") int size, @Param("offset") int offset);

    // 총 개수 조회
    public int forHelperMatchingTotalCount(); 

    // 페이징 목록 조회: size, offset 직접 파라미터로 받음
    public List<Map<String, Object>> findMatchingListPaged(@Param("size") int size, @Param("offset") int offset);

    // 전체 개수 조회: 파라미터 없음
    public int countMatchingList();

    public List<Map<String, Object>> findMatchingCancelListPaged(@Param("size") int size, @Param("offset") int offset);

    public int findMatchingCancelListCount();

    public List<Map<String, Object>> findNowHelperListPaged(@Param("size") int size, @Param("offset") int offset);

    public int findNowHelperListCount();

    public List<Map<String, Object>> findBlackHelperListPaged(@Param("size") int size, @Param("offset") int offset);

    public int findBlackHelperListCount();

    public int countType();
    public void insertDefaultTypes();

    public int countLevel();
    public void insertDefaultLevels();

    public List<Map<String, Object>> countByDisabilityName();

    public List<Map<String, Object>> countByMajor();

}




    //     <select id="findHelperByFindStdId" parameterType="int">
    //     SELECT * FROM bf_register_helper_student WHERE find_std_id = #{findStdId} LIMIT 1
    // </select>

    // <select id="blackHelperList" resultType="map">
    // SELECT 
    // brhs.id,
    // s.name AS std_name,
    // s.student_no,
    // d.name AS major_name,
    // s.phone
    // FROM bf_register_helper_student brhs 
    // INNER JOIN student s ON brhs.find_std_id = s.id
    // INNER JOIN department d ON s.major = d.id
    // WHERE helper_status = '활동 정지'
    // </select>
    












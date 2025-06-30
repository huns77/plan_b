package com.choongang.univ.barrierfree.register.service;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.web.multipart.MultipartFile;
import com.choongang.univ.barrierfree.community.feedback.service.BarrierfreeFeedbackServiceImpl;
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
import com.choongang.univ.barrierfree.register.mapper.BarrierfreeRegisterSqlMapper;
import com.choongang.univ.portal.dto.SemesterDto;


@Service
public class BarrierfreeRegisterServiceImpl {

    private final BarrierfreeFeedbackServiceImpl barrierfreeFeedbackServiceImpl;


    @Autowired
    private BarrierfreeRegisterSqlMapper barrierfreeRegisterSqlMapper;

    

    BarrierfreeRegisterServiceImpl(BarrierfreeFeedbackServiceImpl barrierfreeFeedbackServiceImpl) {
        this.barrierfreeFeedbackServiceImpl = barrierfreeFeedbackServiceImpl;
    }

    // 학생 등록
    public void disabilityStudentRegister(BfRegisterDisabilityStudentDto disabilityStudentDto){
        barrierfreeRegisterSqlMapper.createDisabilityStudent(disabilityStudentDto);
    }

    // 학생 정보 등록
    public void disabilityInfoRegister(BfRegisterDisabilityInfoDto disabilityInfoDto){
        barrierfreeRegisterSqlMapper.createDisabilityInfo(disabilityInfoDto);
    }

    // 학생 id로 장애학생 등록정보 찾기
    public BfRegisterDisabilityStudentDto getDisabilityStudentByFindStdId(int findStdId){
        return barrierfreeRegisterSqlMapper.findDisabilityStudentByFindStdId(findStdId);
    }


    // 장애학생이 도우미 신청 등록
    public void AskHelperRegister(BfRegisterAskHelperDto askHelperDto){
        barrierfreeRegisterSqlMapper.createAskHelper(askHelperDto);
    }

    // 신청일 기준 다음학기에 등록 (장애학생, 도우미학생 신청 및 매칭)
    public SemesterDto getNextSemester(){
        return barrierfreeRegisterSqlMapper.findNextSemester(LocalDateTime.now());
    }

    // 장애학생 중복 신청 방지
    public boolean checkAskHelper(int dsId, int semesterId) {
        BfRegisterAskHelperDto askHelper = barrierfreeRegisterSqlMapper.findAskHelperByDsId(dsId, semesterId);
        return askHelper != null;
    }

    // 도우미 학생 등록
    public void helperStudentRegister(BfRegisterHelperStudentDto helperStatusDto){
        barrierfreeRegisterSqlMapper.createHelperStudent(helperStatusDto);
    }

    // 도우미학생 중복 신청 방지
    public boolean checkHelperStudent(int findStdId, int semesterId) {
        BfRegisterHelperStudentDto helperStudent = barrierfreeRegisterSqlMapper.findHelperStudentBySemesterId(findStdId, semesterId);
        return helperStudent != null;
    }

    // 도우미 학생 id 받아오기 위함
    public BfRegisterHelperStudentDto getHelperStudent(int findStdId) {
    return barrierfreeRegisterSqlMapper.findHelperByFindStdId(findStdId);
    }


    // 장애학생 id로 장애학생 정보 찾기
    // 장애학생 1명이 정보 여러명일거 대비해서 List로 받음
    public List<Map<String , Object>> forDsInfo(int dsId){
        return barrierfreeRegisterSqlMapper.forDsInfoModalMap(dsId);
    }

    // 매칭 id로 매칭 정보 찾기
    public List<Map<String, Object>> forMatchingInfo(int id){
        return barrierfreeRegisterSqlMapper.forMatchingModalMap(id);
    }

    // 관리자 페이지용 - 전체 장애학생 리스트 띄우기 위함
    public List<Map<String, Object>> getAllDisabilityStudents(){
        return barrierfreeRegisterSqlMapper.forDsPageMap();
    }

    // 학생 삭제용
    public void deleteDs(int id){
        barrierfreeRegisterSqlMapper.deleteDsById(id);
    }

    // 관리자 페이지 - 매칭용 (장애학생)
    public List<Map<String, Object>> getAllDsMatching(){
        return barrierfreeRegisterSqlMapper.forDsMatching();
    }

    // 관리자 페이지 - 매칭용 (도우미학생)
    public List<Map<String, Object>> getAllHelperMatching(){
        return barrierfreeRegisterSqlMapper.forHelperMatching();
    }

    // 학생 매칭용
    public void HelperMatchingRegister(BfRegisterHelperMatchingDto helperMatchingDto){
        barrierfreeRegisterSqlMapper.createHelperMatching(helperMatchingDto);
    }

    // 학생 매칭할때 정보(일정)
    public void MatchingInfoRegister(BfRegisterMatchingInfoDto matchingInfoDto){
        barrierfreeRegisterSqlMapper.createMatchingInfo(matchingInfoDto);
    }

    // 얘 활동 정지 먹었는지 여부
    public boolean getHelperHistory(int findStdId){
        return barrierfreeRegisterSqlMapper.findHelperHistory(findStdId);
    }

    // 장애학생이 도우미 신청 (현재 매칭 여부 변경) 
    public void updateCurrentStatus(int id){
        barrierfreeRegisterSqlMapper.changeCurrentStatus(id);
    }

    // 도우미학생 (활동상태 변경)
    public void updateHelperStatus(int id){
        barrierfreeRegisterSqlMapper.changeHelperStatus(id);
    }

    // 관리자 페이지 - 매칭 학생들 리스트 보기
    public List<Map<String, Object>> getMatchingList(){
        return barrierfreeRegisterSqlMapper.findMatchingList();
    }

    // 매칭 중도 취소하는 경우
    public void updateMatchingCancel(int id){
        barrierfreeRegisterSqlMapper.changeMatchingCancel(id);
    }

    // 매칭 취소할때 내용 쓰기위함
    public void matchingCancelRegister(BfRegisterMatchingCancelDto matchingCancelDto){
        barrierfreeRegisterSqlMapper.createMatchingCancel(matchingCancelDto);
    }

    // 매칭 취소된 애들 리스트
    public List<Map<String, Object>> getMatchingCancelList(){
        return barrierfreeRegisterSqlMapper.findMatchingCancelList();
    }

    // 도우미 활동 정지 시키기
    public void updateHelperStop(int id){
        barrierfreeRegisterSqlMapper.changeHelperStop(id);
    }

    // 장애학생 상세페이지용 정보
    public Map<String, Object> getDsInfo(int id){
        return barrierfreeRegisterSqlMapper.forDsDetailInfo(id);
    }

    // 도우미학생 상세페이지용 정보
    public Map<String, Object> getHsInfo(int id){
        return barrierfreeRegisterSqlMapper.forHsDetailInfo(id);
    }

    // 도우미학생 상세페이지용 - 현재 매칭 상태
    public Map<String, Object> getNowHelperInfo(int id){
        return barrierfreeRegisterSqlMapper.nowHelperInfo(id);
    }

    // 도우미학생 상세페이지용 - 과거 매칭 이력
    public List<Map<String, Object>> getBeforeHelperInfoList(int id){
        return barrierfreeRegisterSqlMapper.beforeHelperInfoList(id);
    }

    // 장애학생 상세페이지용 - 현재 매칭 상태
    public Map<String, Object> getNowDsInfo(int id){
        return barrierfreeRegisterSqlMapper.nowDsInfo(id);
    }

    // 장애학생 상세페이지용 - 과거 매칭 이력
    public List<Map<String, Object>> getBeforeDsInfoList(int id){
        return barrierfreeRegisterSqlMapper.beforeDsInfoList(id);
    }


    // 관리자 - 도우미 블랙리스트 목록
    public List<Map<String, Object>> getBlackHelperList(){
        return barrierfreeRegisterSqlMapper.blackHelperList();
    }

    // 관리자 - 현재 활동중인 도우미 목록
    public List<Map<String, Object>> getNowHelperList(){
        return barrierfreeRegisterSqlMapper.nowHelperList();
    }

    // 매칭 취소 사유 보는 모달
    public Map<String, Object> forCancel(int matchingId){
        return barrierfreeRegisterSqlMapper.forCancelModalMap(matchingId);
    }

    // 후기 보는 모달
    public Map<String, Object> forAfter(int matchingId){
        return barrierfreeRegisterSqlMapper.forAfterModalMap(matchingId);
    }

    // 매칭 id로 매칭 기본정보만
    public BfRegisterHelperMatchingDto getMatchingInfoById(int id){
        return barrierfreeRegisterSqlMapper.findMatchingInfoById(id);
    }

    // 매칭 id로 장애학생, 도우미학생 정보만
    public Map<String, Object> getMatchingDetailById(int matchingId){
        return barrierfreeRegisterSqlMapper.findMatchingDetailById(matchingId);
    }

    // 활동 후기 보는 모달
    public Map<String, Object> forCheckInfo(int matchingId, int weekId){
        return barrierfreeRegisterSqlMapper.forCheckModalMap(matchingId, weekId);
    }

    // 기본적으로 후기 등록할때 쓰는 것
    public void presentRegister(int matchingId, int weekId){
        barrierfreeRegisterSqlMapper.createPresent(matchingId, weekId);

    }

    // 이상 있을 때
    public void updateHelperPresent(BfRegisterHelperStatusDto helperStatusDto){
        barrierfreeRegisterSqlMapper.changeHelperPresent(helperStatusDto);
    }

    // 이건 한 학기 끝나고 종합 후기 쓸때
    public void matchingAfter(BfRegisterMatchingAfterDto afterDto){
        barrierfreeRegisterSqlMapper.insertMatchingAfter(afterDto);
    }

    // 얘가 학기 끝나고 후기 썼는지 안썼는지 알기 위함
    public boolean doesReviewExist(int matchingId) {
        return barrierfreeRegisterSqlMapper.checkMatchingAfterExists(matchingId) > 0;
    }

    // 학기id로 학기 끝나는 날을 구해보자
    public LocalDate getSemesterEndDateById(int id){
        return barrierfreeRegisterSqlMapper.findSemesterEndDateById(id);
    }

    // 현재를 기준으로 학기id를 가져온다
    public Integer getCurrentSemesterId(LocalDate today) {
        return barrierfreeRegisterSqlMapper.findCurrentSemesterId(today);
    }

    // 학기 끝나고 매칭 상태 변경을 위함
    public void updateMatchingBySemesterId(int semesterId){
        barrierfreeRegisterSqlMapper.changeMatchingBySemesterId(semesterId);
    }

    public void updateHelperStatusBySemesterId(int semesterId){
        barrierfreeRegisterSqlMapper.changeHelperStatusBySemesterId(semesterId);
    }

    // 기초 정보 등록을 위한 2개 코드
    public int countInfo() {
        return barrierfreeRegisterSqlMapper.countType() + barrierfreeRegisterSqlMapper.countLevel();
    }

    public void insertInfo(){
        barrierfreeRegisterSqlMapper.insertDefaultLevels();
        barrierfreeRegisterSqlMapper.insertDefaultTypes();
    }





    // 주차 등록을 위한 gpt와의 협업

    public void registerWeekSchedule(BfRegisterWeekScheduleDto dto) {
        System.out.println("받은 DTO: " + dto);
        LocalDate semesterStart = barrierfreeRegisterSqlMapper.selectSemesterStartDateById(dto.getSemesterId());
        System.out.println("학기 시작일: " + semesterStart);
        dto.calculateWeekNum(semesterStart);
        System.out.println("계산 후 DTO: " + dto);
        barrierfreeRegisterSqlMapper.insertWeekSchedule(dto);
        System.out.println("insert 완료");
    }

    public void registerAllWeekSchedules(int semesterId) {
        LocalDate semesterStart = barrierfreeRegisterSqlMapper.selectSemesterStartDateById(semesterId);
        int totalWeeks = 16; // 필요한 주차 수

        for (int i = 0; i < totalWeeks; i++) {
            BfRegisterWeekScheduleDto dto = new BfRegisterWeekScheduleDto();
            dto.setSemesterId(semesterId);
            dto.setStartDate(semesterStart.plusWeeks(i));
            dto.setEndDate(semesterStart.plusWeeks(i).plusDays(6));
            dto.calculateWeekNum(semesterStart);
            barrierfreeRegisterSqlMapper.insertWeekSchedule(dto); 
        }
    }

    // 날짜 중복등록 방지용
    public int countWeekSchedules(int semesterId){
        return barrierfreeRegisterSqlMapper.countWeekSchedulesBySemesterId(semesterId);
    }

    // 매칭 페이지용 표
    public List<Map<String, Object>> getHelperStatusByMatchingId(int matchingId){
        return barrierfreeRegisterSqlMapper.findHelperStatusByMatchingId(matchingId);
    }

    // 진짜 뭐하는 짓이냐 세션id로 매칭 아이디 찾을라고
    public int getMatchingIdByStdId(int findStdId){
        return barrierfreeRegisterSqlMapper.findMatchingIdByStdId(findStdId);
    }

    // 차트용 - 장애유형별 구별
    public List<Map<String, Object>> forDisabilityNameChart(){
        return barrierfreeRegisterSqlMapper.countByDisabilityName();
    };

    // 차트용 - 학과별
    public List<Map<String, Object>> forMajorChart(){
        return barrierfreeRegisterSqlMapper.countByMajor();
    }

    // 페이징용 장애학생 전체
    public Map<String, Object> getPagedDisabilityStudents(int page, int size, String keyword) {
        int offset = (page - 1) * size;
        List<Map<String, Object>> list = barrierfreeRegisterSqlMapper.forDsPageMapPaging(offset, size, keyword);
        int total = barrierfreeRegisterSqlMapper.forDsTotalCount(keyword);
        int totalPages = (int) Math.ceil((double) total / size);

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("totalPages", totalPages);
        result.put("page", page);
        return result;
    }


    // 매칭리스트 - 장애학생용 페이징
    public Map<String, Object> getPagedDsMathing(int page, int size) {
        int offset = (page - 1) * size;
        List<Map<String, Object>> list = barrierfreeRegisterSqlMapper.forDsMatchingPaging(size, offset);
        int total = barrierfreeRegisterSqlMapper.forDsMatchingTotalCount();
        int totalPages = (int) Math.ceil((double) total / size);

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("totalPages", totalPages);
        result.put("currentPage", page);
        result.put("pageSize", size);
        result.put("totalCount", total);

        return result;
    }

    // 매칭리스트 - 도우미학생용 페이징
    public Map<String, Object> getPagedHelperMatching(int page, int size) {
        int offset = (page - 1) * size;
        List<Map<String, Object>> list = barrierfreeRegisterSqlMapper.forHelperMatchingPaging(size, offset);
        int total = barrierfreeRegisterSqlMapper.forHelperMatchingTotalCount();
        int totalPages = (int) Math.ceil((double) total / size);

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("totalPages", totalPages);
        result.put("currentPage", page);
        result.put("pageSize", size);
        result.put("totalCount", total);

        return result;
    }

    // 현재 활동중인 매칭 - 페이징
        public Map<String, Object> getPagedNowMatching(int page, int size) {
        int offset = (page - 1) * size;
        List<Map<String, Object>> list = barrierfreeRegisterSqlMapper.findMatchingListPaged(size, offset);
        int total = barrierfreeRegisterSqlMapper.countMatchingList();
        int totalPages = (int) Math.ceil((double) total / size);

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("totalPages", totalPages);
        result.put("currentPage", page);
        result.put("pageSize", size);
        result.put("totalCount", total);

        return result;
    }

    // 매칭 취소 리스트 - 페이징
    public Map<String, Object> getPagedMatchingCancel(int page, int size) {
        int offset = (page - 1) * size;
        List<Map<String, Object>> list = barrierfreeRegisterSqlMapper.findMatchingCancelListPaged(size, offset);
        int total = barrierfreeRegisterSqlMapper.findMatchingCancelListCount();
        int totalPages = (int) Math.ceil((double) total / size);

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("totalPages", totalPages);
        result.put("currentPage", page);
        result.put("pageSize", size);
        result.put("totalCount", total);

        return result;
    }

    // 도우미 전체 명단 - 페이징
        public Map<String, Object> getPagedNowHelper(int page, int size) {
        int offset = (page - 1) * size;
        List<Map<String, Object>> list = barrierfreeRegisterSqlMapper.findNowHelperListPaged(size, offset);
        int total = barrierfreeRegisterSqlMapper.findNowHelperListCount();
        int totalPages = (int) Math.ceil((double) total / size);

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("totalPages", totalPages);
        result.put("currentPage", page);
        result.put("pageSize", size);
        result.put("totalCount", total);

        return result;
    }

    // 도우미 블랙 명단 - 페이징
        public Map<String, Object> getPagedBlckList(int page, int size) {
        int offset = (page - 1) * size;
        List<Map<String, Object>> list = barrierfreeRegisterSqlMapper.findBlackHelperListPaged(size, offset);
        int total = barrierfreeRegisterSqlMapper.findBlackHelperListCount();
        int totalPages = (int) Math.ceil((double) total / size);

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("totalPages", totalPages);
        result.put("currentPage", page);
        result.put("pageSize", size);
        result.put("totalCount", total);

        return result;
    }


    //     public List<Map<String, Object>> findNowHelperListPaged(@Param("size") int size, @Param("offset") int offset);

    // public int findNowHelperListCount();






    // 장애인 증명서용
    public BfRegisterDisabilityStudentDto saveDisabilityStudentPdf(MultipartFile file) {

        String uploadRootPath = "C:/uploadFiles/Barrierfree/Register/DisabilityStudent/";

        // 파일명 충돌 방지
        String uuid = UUID.randomUUID().toString();
        long currentTime = System.currentTimeMillis();
        String filename = uuid + "_" + currentTime;

        // 확장자
        String ext = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
        filename += ext;

        // 폴더 생성
        File dir = new File(uploadRootPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try {
            File targetFile = new File(dir, filename);
            file.transferTo(targetFile);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 경로 DTO에 저장
        BfRegisterDisabilityStudentDto dto = new BfRegisterDisabilityStudentDto();
        dto.setFileLink("/uploadFiles/Barrierfree/Register/DisabilityStudent/" + filename);
        return dto;
    }

    // 장애학생 - 도우미 신청용
    public BfRegisterAskHelperDto saveAskHelperPdf(MultipartFile file) {

        String uploadRootPath = "C:/uploadFiles/Barrierfree/Register/AskHelperPdf/";

        // 파일명 충돌 방지
        String uuid = UUID.randomUUID().toString();
        long currentTime = System.currentTimeMillis();
        String filename = uuid + "_" + currentTime;

        // 확장자
        String ext = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
        filename += ext;

        // 폴더 생성
        File dir = new File(uploadRootPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try {
            File targetFile = new File(dir, filename);
            file.transferTo(targetFile);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 경로 DTO에 저장
        BfRegisterAskHelperDto dto = new BfRegisterAskHelperDto();
        dto.setFileLink("/uploadFiles/Barrierfree/Register/AskHelperPdf/" + filename);
        return dto;
    }

    // 도우미 학생 지원용
    public BfRegisterHelperStudentDto saveHelperStudentPdf(MultipartFile file) {

        String uploadRootPath = "C:/uploadFiles/Barrierfree/Register/HelperStudentPdf/";

        // 파일명 충돌 방지
        String uuid = UUID.randomUUID().toString();
        long currentTime = System.currentTimeMillis();
        String filename = uuid + "_" + currentTime;

        // 확장자
        String ext = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
        filename += ext;

        // 폴더 생성
        File dir = new File(uploadRootPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try {
            File targetFile = new File(dir, filename);
            file.transferTo(targetFile);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 경로 DTO에 저장
        BfRegisterHelperStudentDto dto = new BfRegisterHelperStudentDto();
        dto.setFileLink("/uploadFiles/Barrierfree/Register/HelperStudentPdf/" + filename);
        return dto;
    }

}

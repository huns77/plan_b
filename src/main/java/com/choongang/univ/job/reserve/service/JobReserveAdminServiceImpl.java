package com.choongang.univ.job.reserve.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.choongang.univ.job.reserve.dto.JobBuildingDto;
import com.choongang.univ.job.reserve.dto.JobCollegeDto;
import com.choongang.univ.job.reserve.dto.JobLectureReserveDto;
import com.choongang.univ.job.reserve.dto.JobRoomDto;
import com.choongang.univ.job.reserve.dto.JobRoomFullDto;
import com.choongang.univ.job.reserve.dto.JobRoomImageDto;
import com.choongang.univ.job.reserve.mapper.JobResereveAdminSqlMapper;
import com.choongang.univ.residence.rental.service.RentalFileService;
import net.coobird.thumbnailator.Thumbnails;

@Service
public class JobReserveAdminServiceImpl {

    private final RentalFileService rentalFileService;

    @Autowired
    private JobResereveAdminSqlMapper jobResereveAdminSqlMapper;

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    JobReserveAdminServiceImpl(RentalFileService rentalFileService) {
        this.rentalFileService = rentalFileService;
    }

    public void markAsRefunded(int id){
        jobResereveAdminSqlMapper.markAsRefunded(id);
    }

    // 대시보드 관련

    // 총 예약수
    public int countReserveService() {
        return jobResereveAdminSqlMapper.countReserve();
    }

    // 총 결제 금액
    public int countSumReserve(){
        return jobResereveAdminSqlMapper.sumReserve();
    }

    // 현월 결제 금액
    public int getTotalPaymentBetween(LocalDate startDate , LocalDate endDate){
        return jobResereveAdminSqlMapper.getMonthSumReserve(startDate, endDate);
    }

    /* 강의실 관련 */

    // 강의실 정보 총정리 메서드
    public JobRoomFullDto getRoomFullInfoService(int id) {
        return jobResereveAdminSqlMapper.getRoomFullInfo(id);
    }

    public int registerRoomAndGetId(JobRoomDto dto) {
        jobResereveAdminSqlMapper.insertRoom(dto); // insert + <selectKey>로 roomId 채움
        return dto.getId(); // @SelectKey로 채워진 PK 반환
    }

    public void insertRoomImageService(int roomId, String fileName) {
        JobRoomImageDto jobRoomImageDto = new JobRoomImageDto();
        jobRoomImageDto.setRoomId(roomId);
        jobRoomImageDto.setImgLink(fileName);
        jobResereveAdminSqlMapper.insertRoomImage(jobRoomImageDto);
    }

    public void updateRoomImage(int roomId, String fileName) {
        JobRoomDto room = new JobRoomDto();
        room.setId(roomId);
        room.setImgLink(fileName);
        jobResereveAdminSqlMapper.updateRoomImage(room);
    }

    public String saveImage(byte[] buffer, String originalFilename, String type) throws IOException {
        String baseDir = fileRootPath + "/room/" + type + "/";
        File dir = new File(baseDir);
        if (!dir.exists())
            dir.mkdirs();

        String fileName = System.currentTimeMillis() + "_" + UUID.randomUUID()
                + originalFilename.substring(originalFilename.lastIndexOf("."));

        Thumbnails.of(new ByteArrayInputStream(buffer)).scale(1.0).toFile(baseDir + fileName);
        // 👉 img_link에 상대경로로 저장하도록 변경
        String relativePath = "room/" + type + "/" + fileName;
        return relativePath;
    }

    // 단과대 가져오기
    public List<JobCollegeDto> getAllColleges() {
        return jobResereveAdminSqlMapper.findAllColleges();
    }

    // 단과대 기반 건물정보찾기
    public List<JobBuildingDto> getBuildingsByCollege(int collegeId) {
        return jobResereveAdminSqlMapper.selectBuildingsByCollegeId(collegeId);
    }

    // 단과대명
    public String selectCollegeName(int buildingId) {
        return jobResereveAdminSqlMapper.selectCollegeNameByBuildingId(buildingId);
    }

    public List<JobRoomDto> getRoomsByBuildingService(int buildingId) {
        return jobResereveAdminSqlMapper.getRoomsByBuildingMapper(buildingId);
    }

    // selectList
    public List<Map<String, Object>> getFilteredRooms(Map<String, Object> filterParams) {
        return jobResereveAdminSqlMapper.selectRoomWithBuilding(filterParams);
    }

    // 카드형 selectList - 06 23
    public List<JobRoomFullDto> getFilterimgRooms(Map<String, Object> filterParams) {
        return jobResereveAdminSqlMapper.getRoomFilterFullList(filterParams);
    }

    // 강의실 여러개
    public List<Map<String, Object>> getRooms() {
        return jobResereveAdminSqlMapper.roomListAndBuildingName();
    }

    // 강의실 단1개
    public JobRoomDto roomDtoService(int id) {
        return jobResereveAdminSqlMapper.getRoomDto(id);
    }

    public int getCollegeIdService(int id) {
        return jobResereveAdminSqlMapper.getCollegeId(id);
    }

    // 수정 정보등록
    public void updateRoomDtoService(JobRoomDto jobRoomDto) {
        jobResereveAdminSqlMapper.updateRoomDto(jobRoomDto);
    }

    @Transactional
    public int deleteRoomWithCascade(int roomId) {
        int updated = jobResereveAdminSqlMapper.softDeleteRoom(roomId);
        if (updated == 0) {
            throw new RuntimeException("❌ 강의실이 존재하지 않거나 이미 삭제됨");
        }

        return jobResereveAdminSqlMapper.cancelReservationsByRoomId(roomId);
    }

    // 강의실 리스트 (모든정보)
    public List<JobRoomFullDto> getRoomFullDtoList() {
        return jobResereveAdminSqlMapper.getRoomFullList();
    }

    /* 예약 관련 */

    // 예약자 전체 가져오기
    public List<JobLectureReserveDto> selectAllReservationService() {
        return jobResereveAdminSqlMapper.selectAllReservation();
    }

    // 예약 취소 요청: 학생 - 강의실예약번호
    public void cancelReservationService(int id) {
        jobResereveAdminSqlMapper.cancelReservation(id);
    }

    // 예약 취소 확정: 관리자 - 강의실 예약번호
    public void cancelReservationGrantService(int id) {
        jobResereveAdminSqlMapper.cancelReservationGrant(id);
    }

}

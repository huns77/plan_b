package com.choongang.univ.residence.rental.service;

import java.sql.Timestamp;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomDto;
import com.choongang.univ.residence.main.dto.ResidenceStudentDto;
import com.choongang.univ.residence.rental.dto.rentalApplyDTO;
import com.choongang.univ.residence.rental.dto.residenceDamagedItemDTO;
import com.choongang.univ.residence.rental.dto.residenceLostItemDTO;
import com.choongang.univ.residence.rental.dto.residencePointLogDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDetailedCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceReturnRentalItemDto;
import com.choongang.univ.residence.rental.mapper.residenceRentalMapper;

@Service
public class residenceRentalService {
    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    @Value("${deposit.kakao.api.secret-key}")
    private String secretKey;

    @Value("${deposit.kakao.api.cid}")
    private String cid;

    @Value("${deposit.kakao.api.approval-url}")
    private String approvalUrl;

    @Value("${deposit.kakao.api.cancel-url}")
    private String cancelUrl;

    @Value("${deposit.kakao.api.fail-url}")
    private String failUrl;

    @Autowired
    private residenceRentalMapper residenceRentalMapper;

    public List<residenceRentalItemCategoryDTO> findAllBigCategoryNames(){
        return residenceRentalMapper.findAllBigCategoryNames();
    }

    public void saveMiddleCategory(residenceRentalItemDetailedCategoryDTO rentalItemDetailedCategoryDTO){
        residenceRentalMapper.saveMiddleCategory(rentalItemDetailedCategoryDTO);
    }

    public List<residenceRentalItemDetailedCategoryDTO> findAllMiddleCategoryNames(){
        return residenceRentalMapper.findAllMiddleCategoryNames();
    }
    public List<residenceRentalItemDetailedCategoryDTO> getMiddleCategoryByBigCategoryId(int id){
        return residenceRentalMapper.findMiddleCategoryByBigCategoryId(id);
    }
    
    public void registerRentalItem(residenceRentalItemDTO rentalItemDTO){
        residenceRentalMapper.registerRentalItem(rentalItemDTO);
    }
    public void saveDetailedItem(int id, String name){
        residenceRentalMapper.createDetailedItem(id, name);
    }

    public List<residenceRentalItemDTO> getModelCategoryByMiddleCategoryId(int id){
        return residenceRentalMapper.findModelCategoryByMiddleCategoryId(id);
    }

    // 목록 보여주기 물품 목록
    public List<residenceRentalItemDTO> getAllItemList(){
        return residenceRentalMapper.showAllItemList();
    }
    // 카테고리 물품
    public List<residenceRentalItemDTO> getCategoryItemList(int itemId){
        return residenceRentalMapper.showCategoryItemList(itemId);
    }
    // 큰카테고리별 작은 카테고리 리스트
    public List<String> getCategoryListByBigCateId(int id){
        List<String> cateList = residenceRentalMapper.findCategoryListByBigCateId(id);
        return cateList;
    }

    // 작은 카테로 큰카테 찾기
    public residenceRentalItemCategoryDTO getCategoryByDetailedCateId(int id){
        return residenceRentalMapper.findCategoryByDetailedCateId(id);
    }
    public int getRegisterCountByItemName(String name){
        return residenceRentalMapper.findRegisterCountByItemName(name);
    }
    public residenceRentalItemDetailedCategoryDTO getDetailCateDtoByDetailedCateId(int id){
        return residenceRentalMapper.findDetailCateDtoByDetailedCateId(id);
    }

    public List<residenceRentalItemDTO> getRentalItemDtoListByBigCateId(int id){
        return residenceRentalMapper.findRentalItemDtoListByBigCateId(id);
    }

    //승인 대기중인 애들
    public List<residenceRentalItemDTO> getRentalItemDtoListWhereWaitForApprove(){
        return residenceRentalMapper.findRentalItemDtoListWhereWaitForApprove();
    }
    public List<residenceRentalItemDTO> getItemDtoWhereWaitForApproveByItemId(int id){
        return residenceRentalMapper.findItemDtoWhereWaitForApproveByItemId(id);
    }

    //분실물 dto itemId로 최근꺼 하나 가져오기
    public Integer getRecentApplyIdByItemId(int id){
        return residenceRentalMapper.findRecentApplyIdByItemId(id);
    }
    public residenceDamagedItemDTO getDamagedItemDtoByApplyId(int applyId){
        return residenceRentalMapper.findDamagedItemDtoByApplyId(applyId);
    }

    public int getApplyIdByDamagedItemId(int itemId){
        return residenceRentalMapper.findApplyIdByDamagedItemId(itemId);
    }

    public void updateStatusToAvailableByItemId(int id){
        residenceRentalMapper.updateStatusToAvailableByItemId(id);
    }

    // 요청 리스트
    public List<Map<String, Object>> getRequestRentalItemList(){
        List<Map<String, Object>> result = residenceRentalMapper.findRequestRentalItemList();
        List<Map<String, Object>> newResult = new ArrayList<>();
        for (Map<String, Object> row : result) {
            Timestamp appliedAtTs = (Timestamp) row.get("applied_at");
            String appliedAtStr = appliedAtTs != null
                    ? appliedAtTs.toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
                    : "날짜 없음";

            int itemId = (int)row.get("item_id");
            String itemName = (String)row.get("item_name");
            String studentName = row.get("student_name") != null ? (String) row.get("student_name") : "이름 없음";
            String studentNumber = row.get("student_number") != null ? (String) row.get("student_number") : "학번 없음";
            String buildingName = row.get("building_name") != null ? (String) row.get("building_name") : "건물명 없음";
            Integer roomNumber = row.get("room_number") != null ? (Integer) row.get("room_number") : 0;
            String phone = row.get("student_phone") != null ? (String) row.get("student_phone") : "전화번호 없음";
            int applyId = (int)row.get("apply_id");

            Map<String, Object> map = new HashMap<>();
            map.put("appliedAt", appliedAtStr);
            map.put("itemId", itemId);
            map.put("itemName", itemName);
            map.put("studentName", studentName);
            map.put("studentNumber", studentNumber);
            map.put("buildingName", buildingName);
            map.put("roomNumber", roomNumber);
            map.put("phone", phone);
            map.put("applyId", applyId);

            newResult.add(map);
        }
        return newResult;
    }
    // 반납 요청 리스트
    public List<Map<String, Object>> getRequestReturnItemList(){
        List<Map<String, Object>> result = residenceRentalMapper.findRequestReturnItemList();
        List<Map<String, Object>> newResult = new ArrayList<>();
        for (Map<String, Object> row : result) {

            // LocalDateTime 문자열로 변환해서 넘기기 
            // LocalDateTime appliedAt = (LocalDateTime)row.get("applied_at");
            // DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            // String appliedAtStr = appliedAt != null ? appliedAt.format(formatter) : "날짜 없음";
            Timestamp appliedAtTs = (Timestamp) row.get("applied_at");
            String appliedAtStr = appliedAtTs != null
                    ? appliedAtTs.toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
                    : "날짜 없음";

            int itemId = (int)row.get("item_id");
            String itemName = (String)row.get("item_name");
            String studentName = row.get("student_name") != null ? (String) row.get("student_name") : "이름 없음";
            String studentNumber = row.get("student_number") != null ? (String) row.get("student_number") : "학번 없음";
            String buildingName = row.get("building_name") != null ? (String) row.get("building_name") : "건물명 없음";
            Integer roomNumber = row.get("room_number") != null ? (Integer) row.get("room_number") : 0;
            String phone = row.get("student_phone") != null ? (String) row.get("student_phone") : "전화번호 없음";
            int applyId = (int)row.get("apply_id");
            int itemLimitHours = (int)row.get("item_limit_hours");
            String remainingTimeStr;

            Map<String, Object> map = new HashMap<>();

            if (appliedAtTs == null) {
                remainingTimeStr = "날짜 없음";
            } else {
                // 1. 신청 시간
                LocalDateTime appliedAt = appliedAtTs.toLocalDateTime();

                // 2. 마감 시간 = 신청 시간 + 제한 시간
                LocalDateTime deadline = appliedAt.plusHours(itemLimitHours);

                // 3. 현재 시간
                LocalDateTime now = LocalDateTime.now();

                // 4. 시간 차이 계산
                Duration duration = Duration.between(now, deadline);
                long diffMinutes = duration.toMinutes();
                long absMinutes = Math.abs(diffMinutes);

                // 5. 출력 문자열 결정
                long days = absMinutes / (60 * 24);
                long hours = (absMinutes % (60 * 24)) / 60;
                long minutes = absMinutes % 60;

                if (diffMinutes > 0) {
                    // 남은 시간
                    if (days > 0) {
                        remainingTimeStr = String.format("%d일 %02d:%02d", days, hours, minutes);
                    } else {
                        remainingTimeStr = String.format("%02d:%02d", hours, minutes);
                    }
                    map.put("remainingTime", "ok");
                    map.put("appliedAt", remainingTimeStr);
                } else if (diffMinutes < 0) {
                    // 초과 시간
                    if (days > 0) {
                        remainingTimeStr = String.format("%d일 %02d:%02d 초과", days, hours, minutes);
                    } else {
                        remainingTimeStr = String.format("%02d:%02d 초과", hours, minutes);
                    }
                    map.put("remainingTime", "over");
                    map.put("appliedAt", remainingTimeStr);
                }

            map.put("itemId", itemId);
            map.put("itemName", itemName);
            map.put("studentName", studentName);
            map.put("studentNumber", studentNumber);
            map.put("buildingName", buildingName);
            map.put("roomNumber", roomNumber);
            map.put("phone", phone);
            map.put("applyId", applyId);

            newResult.add(map);
        }}
        return newResult;
    }

    // 반납 임박 목록
    public List<Map<String, Object>> getHaveToQuickReturnItemByResiStuId(int studentId){
        List<Map<String, Object>> mapList = residenceRentalMapper.findHaveToQuickReturnItemByResiStuId(studentId);
        List<Map<String, Object>> newResult = new ArrayList<>();
        for (Map<String, Object> row : mapList) {

            // LocalDateTime 문자열로 변환해서 넘기기 
            // LocalDateTime appliedAt = (LocalDateTime)row.get("applied_at");
            // DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            // String appliedAtStr = appliedAt != null ? appliedAt.format(formatter) : "날짜 없음";
            Timestamp appliedAtTs = (Timestamp) row.get("applied_at");

            int itemId = (int)row.get("item_id");
            String itemName = (String)row.get("item_name");
            int itemLimitHours = (int)row.get("item_limit_hours");
            String remainingTimeStr;

            Map<String, Object> map = new HashMap<>();

            if (appliedAtTs == null) {
                remainingTimeStr = "날짜 없음";
            } else {
                // 1. 신청 시간
                LocalDateTime appliedAt = appliedAtTs.toLocalDateTime();

                // 2. 마감 시간 = 신청 시간 + 제한 시간
                LocalDateTime deadline = appliedAt.plusHours(itemLimitHours);

                System.out.println("appliedAt"+appliedAt);
                System.out.println("deadline"+deadline);

                // 3. 현재 시간
                LocalDateTime now = LocalDateTime.now();

                // 4. 시간 차이 계산
                Duration duration = Duration.between(now, deadline);
                long diffMinutes = duration.toMinutes();
                long absMinutes = Math.abs(diffMinutes);

                // 5. 출력 문자열 결정
                long days = absMinutes / (60 * 24);
                long hours = (absMinutes % (60 * 24)) / 60;
                long minutes = absMinutes % 60;

                if (diffMinutes > 0) {
                    // 남은 시간
                    if (days > 0) {
                        remainingTimeStr = String.format("%d일 %02d:%02d 남음", days, hours, minutes);
                    } else {
                        remainingTimeStr = String.format("%02d:%02d 남음", hours, minutes);
                    }

                    if(diffMinutes <= 10){
                        map.put("remainingTime", "ok");
                        map.put("appliedAt", remainingTimeStr);
                    }

                } else if (diffMinutes < 0) {
                    // 초과 시간
                    if (days > 0) {
                        remainingTimeStr = String.format("%d일 %02d:%02d 초과", days, hours, minutes);
                    } else {
                        remainingTimeStr = String.format("%02d:%02d 초과", hours, minutes);
                    }
                    map.put("remainingTime", "over");
                    map.put("appliedAt", remainingTimeStr);
                }

            map.put("itemId", itemId);
            map.put("itemName", itemName);

            newResult.add(map);
        }}
        return newResult;
    }

    // 반납 처리
    public void returnItemAndUpdateStatusToAvailable(int applyId){
        residenceRentalMapper.addReturnTable(applyId);
        residenceRentalMapper.updateStatusToAvailableByapplyId(applyId);
        // 포인트 환급
        residenceRentalItemDTO itemDTO = residenceRentalMapper.findItemDtoByApplyId(applyId);
        residencePointLogDTO pointLogDTO = new residencePointLogDTO();
        String itemName = itemDTO.getName();
        int point = itemDTO.getRequiredPoint();

        int limitHours = itemDTO.getUsageLimitHours();
        LocalDateTime appliedAt = residenceRentalMapper.findRentalCreatedTimeByApplyId(applyId);

        LocalDateTime deadline = appliedAt.plusHours(limitHours);
        LocalDateTime now = LocalDateTime.now();

        int overdueHours = 0;
        if (now.isAfter(deadline)) {
            overdueHours = (int)Duration.between(deadline, now).toHours(); // 초과된 시간(정수 시간 단위)
        } else {
            overdueHours = 0; // 아직 연체 안됨
        }

        int resiStudentId = residenceRentalMapper.findResiStuIdByApplyId(applyId);
        pointLogDTO.setAmount(point-(10*overdueHours));
        if(overdueHours == 0){
            pointLogDTO.setReason("(반납) "+itemName);
        }else{
            pointLogDTO.setReason("("+overdueHours+"시간 연체) "+itemName);
        }
        pointLogDTO.setResidenceStudentId(resiStudentId);
        residenceRentalMapper.createRentalPointLog(pointLogDTO);
    }

    // 수리중 리스트
    public List<Map<String, Object>> findRepairItemList(){
        List<Map<String, Object>> result = residenceRentalMapper.findRepairItemList();
        List<Map<String, Object>> newResult = new ArrayList<>();
        for (Map<String, Object> row : result) {

            // LocalDateTime 문자열로 변환해서 넘기기 
            // LocalDateTime appliedAt = (LocalDateTime)row.get("applied_at");
            // DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            // String appliedAtStr = appliedAt != null ? appliedAt.format(formatter) : "날짜 없음";
            Timestamp appliedAtTs = (Timestamp) row.get("applied_at");
            String appliedAtStr = appliedAtTs != null
                    ? appliedAtTs.toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
                    : "날짜 없음";

            int itemId = (int)row.get("item_id");
            String itemName = (String)row.get("item_name");
            String studentName = row.get("student_name") != null ? (String) row.get("student_name") : "이름 없음";
            String studentNumber = row.get("student_number") != null ? (String) row.get("student_number") : "학번 없음";
            String buildingName = row.get("building_name") != null ? (String) row.get("building_name") : "건물명 없음";
            Integer roomNumber = row.get("room_number") != null ? (Integer) row.get("room_number") : 0;
            String phone = row.get("student_phone") != null ? (String) row.get("student_phone") : "전화번호 없음";
            String damageContent = row.get("damaged_memo") != null ? (String) row.get("damaged_memo") : "수리 내용 없음";
            String imgLink = row.get("img_link") != null ? (String) row.get("img_link") : "이미지 없음";
            int applyId = (int)row.get("apply_id");

            Map<String, Object> map = new HashMap<>();
            map.put("appliedAt", appliedAtStr);
            map.put("itemId", itemId);
            map.put("itemName", itemName);
            map.put("studentName", studentName);
            map.put("studentNumber", studentNumber);
            map.put("buildingName", buildingName);
            map.put("roomNumber", roomNumber);
            map.put("damageContent", damageContent);
            map.put("imgLink", imgLink);
            map.put("phone", phone);
            map.put("applyId", applyId);

            newResult.add(map);
        }
        return newResult;
    }
    // 분실물 리스트
    public List<Map<String, Object>> findLostItemList(){
        List<Map<String, Object>> result = residenceRentalMapper.findLostItemList();
        List<Map<String, Object>> newResult = new ArrayList<>();
        for (Map<String, Object> row : result) {

            Timestamp appliedAtTs = (Timestamp) row.get("applied_at");
            String appliedAtStr = appliedAtTs != null
                    ? appliedAtTs.toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
                    : "날짜 없음";
            Timestamp lostAtTs = (Timestamp) row.get("lost_at");
            String lostAt = lostAtTs != null
                    ? lostAtTs.toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
                    : "날짜 없음";


            int itemId = (int)row.get("item_id");
            String itemName = (String)row.get("item_name");
            String studentName = row.get("student_name") != null ? (String) row.get("student_name") : "이름 없음";
            String studentNumber = row.get("student_number") != null ? (String) row.get("student_number") : "학번 없음";
            String buildingName = row.get("building_name") != null ? (String) row.get("building_name") : "건물명 없음";
            Integer roomNumber = row.get("room_number") != null ? (Integer) row.get("room_number") : 0;
            String phone = row.get("student_phone") != null ? (String) row.get("student_phone") : "전화번호 없음";
            int applyId = (int)row.get("apply_id");

            Map<String, Object> map = new HashMap<>();
            map.put("appliedAt", appliedAtStr);
            map.put("itemId", itemId);
            map.put("itemName", itemName);
            map.put("studentName", studentName);
            map.put("studentNumber", studentNumber);
            map.put("buildingName", buildingName);
            map.put("roomNumber", roomNumber);
            map.put("phone", phone);
            map.put("applyId", applyId);
            map.put("lostAt", lostAt);

            newResult.add(map);
        }
        return newResult;
    }
    // 전체 대여 현황 @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@여기부터!!!
    public List<Map<String, Object>> findAllRentalRecordList(){
        List<Map<String, Object>> result = residenceRentalMapper.findAllRentalRecordList();
        List<Map<String, Object>> newResult = new ArrayList<>();
        for (Map<String, Object> row : result) {
            Map<String, Object> map = new HashMap<>();
            // 대여 시간
            Timestamp appliedAtTs = (Timestamp) row.get("rental_at");
            String appliedAtStr = appliedAtTs != null
                    ? appliedAtTs.toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
                    : "날짜 없음";
            // 분실 시간
            Timestamp lostAtTs = (Timestamp) row.get("lost_at");
            String lostAt = lostAtTs != null
                    ? lostAtTs.toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
                    : "날짜 없음";
            // 수리 시간
            Timestamp repairAtTs = (Timestamp) row.get("repair_at");
            String repairAt = repairAtTs != null
                    ? repairAtTs.toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
                    : "날짜 없음";
            // 수리 시간
            Timestamp returnAtTs = (Timestamp) row.get("return_at");
            String returnAt = returnAtTs != null
                    ? returnAtTs.toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
                    : "날짜 없음";
            String repairMemo = row.get("repair_memo") != null ? (String) row.get("repair_memo") : "수리 내역 없음";
            if(lostAtTs != null){
                map.put("status", "분실");
                map.put("lostAt", lostAt);
            }else if(repairAtTs != null){
                if(repairMemo!= null){
                    map.put("status", "수리 완료");
                    map.put("repairAt", repairAt);
                }else{
                    map.put("status", "수리 중");
                    map.put("repairAt", repairAt);
                }
            }else if(returnAtTs != null){
                map.put("status", "반납 완료");
                map.put("returnAt", returnAt);
            }else{
                map.put("status", "대여 중");
            }

            int itemId = (int)row.get("item_id");
            String itemName = (String)row.get("item_name");
            String studentName = row.get("student_name") != null ? (String) row.get("student_name") : "이름 없음";
            String studentNumber = row.get("student_number") != null ? (String) row.get("student_number") : "학번 없음";
            String buildingName = row.get("building_name") != null ? (String) row.get("building_name") : "건물명 없음";
            Integer roomNumber = row.get("room_number") != null ? (Integer) row.get("room_number") : 0;
            String phone = row.get("student_phone") != null ? (String) row.get("student_phone") : "전화번호 없음";
            int applyId = (int)row.get("apply_id");

            
            map.put("appliedAt", appliedAtStr);
            map.put("itemId", itemId);
            map.put("itemName", itemName);
            map.put("studentName", studentName);
            map.put("studentNumber", studentNumber);
            map.put("buildingName", buildingName);
            map.put("roomNumber", roomNumber);
            map.put("phone", phone);
            map.put("applyId", applyId);

            newResult.add(map);
        }
        return newResult;
    }

    // 수리 내역
    public residenceDamagedItemDTO getLastRepairAtByApplyId(int id){
        return residenceRentalMapper.findLastRepairAtByApplyId(id);
    }
    // 분실 내역
    public residenceLostItemDTO getLastLostAtByRentalId(int id){
        return residenceRentalMapper.findLastLostAtByRentalId(id);
    }

    // 카테고리 중복 확인
    public boolean existSameMiddleCate(String name){
        return residenceRentalMapper.countExistSameMiddleCategory(name)>0;
    }

    public void deleteItem(int id){
        int itemCount = residenceRentalMapper.findItemCountByItemId(id);
        if(itemCount>1){
            Integer imageExist = residenceRentalMapper.findItemImageExistByItemId(id);
            if(imageExist != null){
                residenceRentalMapper.updateImagesItemIdWhenDeleteItem(id);
            }
        }
        residenceRentalMapper.deleteItemByItemId(id);
    }

    public void updateDamagedInfo(residenceDamagedItemDTO damagedItemDTO){
        residenceRentalMapper.updateDamagedInfo(damagedItemDTO);
    }

    public void updateStatusToRentalByItemId(int id){
        residenceRentalMapper.updateStatusToRentalByItemId(id);
    }
    public void updateStatusToAvailableByapplyId(int id){
        residenceRentalMapper.updateStatusToAvailableByapplyId(id);
    }
    public void addReturnTable(int id){
        residenceRentalMapper.addReturnTable(id);
    }

    // 수리중
    public void updateStatusToFixingByApplyId(int id){
        residenceRentalMapper.updateStatusToFixingByApplyId(id);
    }
    public void createDamagedItem(residenceDamagedItemDTO residenceDamagedItemDTO){
        residenceRentalMapper.createDamagedItem(residenceDamagedItemDTO);
        int applyId = residenceDamagedItemDTO.getApplyId();
        // 포인트 차감 2배(훼손)
        residenceRentalItemDTO itemDTO = residenceRentalMapper.findItemDtoByApplyId(applyId);
        residencePointLogDTO pointLogDTO = new residencePointLogDTO();
        String itemName = itemDTO.getName();
        int point = itemDTO.getRequiredPoint();
        int resiStudentId = residenceRentalMapper.findResiStuIdByApplyId(applyId);
        pointLogDTO.setAmount(-(point*2));
        pointLogDTO.setReason("(훼손) "+itemName);
        pointLogDTO.setResidenceStudentId(resiStudentId);
        residenceRentalMapper.createRentalPointLog(pointLogDTO);
    }

    public int getResiStuIdByLostItemId(int itemId){
        return residenceRentalMapper.findResiStuIdByLostItemId(itemId);
    }

    public int getAllItemQuantityByItemName(String name){
        return residenceRentalMapper.showAllItemQuantityByItemName(name);
    }
    public String getImageByItemId(int id){
        return residenceRentalMapper.showImageByItemId(id);
    }

    // 마지막 대여 기록
    public rentalApplyDTO getLastRentalAtByItemId(int itemId){
        return residenceRentalMapper.findLastRentalAtByItemId(itemId);
    }

    // ㄴ 반납
    public residenceReturnRentalItemDto getLastReturnAtByApplyId(int id){
        return residenceRentalMapper.findLastReturnAtByApplyId(id);
    }

    // 물품 디테일 페이지
    public Map<String, Object> getItemWithCategoriesByItemId(int id){
        Map<String, Object> map = new HashMap<>();
        residenceRentalItemDTO itemDTO = residenceRentalMapper.findRentalItemDtoByItemId(id);
        String bigCategoryName = residenceRentalMapper.findBigCategoryItemId(id);
        String middleCategoryName = residenceRentalMapper.findMiddleCategoryByItemId(id);
        int itemQ = residenceRentalMapper.showAllItemQuantityByItemName(itemDTO.getName());
        String img = residenceRentalMapper.showImageByItemId(id);
        int availableQuantity = residenceRentalMapper.findAvailableCountByItemName(itemDTO.getName());
        rentalApplyDTO rentalApplyDTO = residenceRentalMapper.findLastRentalAtByItemId(itemDTO.getId());
        
        if(rentalApplyDTO != null){
            LocalDateTime recentRentalAt = rentalApplyDTO.getCreatedAt();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            if (recentRentalAt != null) {
                map.put("recentRentalAt", recentRentalAt.format(formatter));
            }
        } else {
            map.put("recentRentalAt", "null");
        }

        
        map.put("availableQ", availableQuantity);
        map.put("itemQ", itemQ);
        map.put("img", img);
        map.put("itemName", itemDTO.getName());
        map.put("userGuide", itemDTO.getUserGuide());
        map.put("createdAt", itemDTO.getCreatedAt());
        map.put("requiredPoint", itemDTO.getRequiredPoint());
        map.put("usageLimitHours", itemDTO.getUsageLimitHours());
        map.put("bigCategoryName", bigCategoryName);
        map.put("middleCategoryName", middleCategoryName);
        return map;
    }

    public List<String> getImgsByitemId(int itemId){
        int sameItemId = residenceRentalMapper.findSameNameIdByItemId(itemId);
        List<String> imgList = residenceRentalMapper.findImgLinkListByItemId(sameItemId);
        return imgList;
    }

    public int getSameNameIdByItemId(int itemId){
        return residenceRentalMapper.findSameNameIdByItemId(itemId);
    }

    // 대표 이미지 찾기
    public String findImageOne(int itemId){
        int sameId = residenceRentalMapper.findSameNameIdByItemId(itemId);
        return residenceRentalMapper.findImgLinkByItemIdOne(sameId);
    }

    // 대여물품 즐찾 여부
    public boolean isStudentLikeItem(int studentId, int itemId){
        return residenceRentalMapper.isStudentLikeItemOrNot(studentId, itemId)>0;
    }
    // 즐찾추가
    public void addBookmark(int studentId, int itemId){
        residenceRentalMapper.addBookmark(studentId, itemId);
    }
    // 즐찾취소
    public void cancleBookmark(int studentId, int itemId){
        residenceRentalMapper.cancleBookmark(studentId, itemId);
    }

    // 분실 신고
    public void reportLostItem(int applyId){
        residenceRentalMapper.setRentalItemStatusToLost(applyId);
        residenceRentalMapper.reportLostItemByApplyId(applyId);
        // 포인트 차감 2배(분실)
        residenceRentalItemDTO itemDTO = residenceRentalMapper.findItemDtoByApplyId(applyId);
        residencePointLogDTO pointLogDTO = new residencePointLogDTO();
        String itemName = itemDTO.getName();
        int point = itemDTO.getRequiredPoint();
        int resiStudentId = residenceRentalMapper.findResiStuIdByApplyId(applyId);
        pointLogDTO.setAmount(-(point*2));
        pointLogDTO.setReason("(분실) "+itemName);
        pointLogDTO.setResidenceStudentId(resiStudentId);
        residenceRentalMapper.createRentalPointLog(pointLogDTO);
    }

    // 대여 신청
    @Transactional
    public void applyRental(int studentId, int itemId){
        int rentalAvailableItemId = residenceRentalMapper.findRentalAvailableItemIdByItemIdForUpdate(itemId);
        residenceRentalMapper.updateStatusToApply(rentalAvailableItemId);  // 상태 '대여신청'으로 변경
        residenceRentalMapper.createApply(studentId, rentalAvailableItemId);

        // 포인트 차감
        residenceRentalItemDTO itemDTO = residenceRentalMapper.findItemDtoByItemId(itemId);
        int point = itemDTO.getRequiredPoint();
        String itemName = itemDTO.getName();
        String reason = "(대여) "+itemName;
        residencePointLogDTO pointLogDTO = new residencePointLogDTO();
        pointLogDTO.setAmount(-point);
        pointLogDTO.setReason(reason);
        pointLogDTO.setResidenceStudentId(studentId);
        residenceRentalMapper.createRentalPointLog(pointLogDTO);
    }

    //신청 취소
    public void cancleRental(int id){
        // 포인트 다시 반환(기록)
        residenceRentalItemDTO itemDTO = residenceRentalMapper.findItemDtoByApplyId(id);
        residencePointLogDTO pointLogDTO = new residencePointLogDTO();
        String itemName = itemDTO.getName();
        int point = itemDTO.getRequiredPoint();
        int resiStudentId = residenceRentalMapper.findResiStuIdByApplyId(id);
        
        LocalDateTime appliedAt = residenceRentalMapper.findRentalCreatedTimeByApplyId(id);
        int limitHours = itemDTO.getUsageLimitHours();
        //  반납 가능 마감 시간 계산
        LocalDateTime deadline = appliedAt.plusHours(limitHours);
        // 현재 시간
        LocalDateTime now = LocalDateTime.now();
        if (!now.isAfter(deadline)) {
            pointLogDTO.setAmount(point);
            pointLogDTO.setReason("(대여취소) "+itemName);
            pointLogDTO.setResidenceStudentId(resiStudentId);
            residenceRentalMapper.createRentalPointLog(pointLogDTO);
        } 

        residenceRentalMapper.updateStatusToAvailableByapplyId(id);
        residenceRentalMapper.cancleRentalByApplyId(id);
    }

    // 학생 번호로 기숙사생 번호 찾기
    public ResidenceStudentDto getResidenceStudentDtoByStId(int id){
        return residenceRentalMapper.findResidenceStudentIdByStId(id);
    }

    // 학생 번호로 학생 인포 가져오기
    public StudentDto getStudentInfoByStudentId(int id){
        return residenceRentalMapper.findStudentInfoByStudentId(id);
    }
    // 대여중
    public int countInUseRentalItemByStudentId(int id){
        return residenceRentalMapper.countInUseRentalItemByStudentId(id);
    }
    public int countAllRentalItemByStudentId(int id){
        return residenceRentalMapper.countAllRentalItemByStudentId(id);
    }


    // 학생 번호로 기숙사방 번호 가져오기
    public ResidenceRoomDto getRoomDtoByStudentId(int id){
        return residenceRentalMapper.findRoomDtoByStudentId(id);
    }

    public residenceRentalItemDTO getItemDtoByItemId(int id){
        return residenceRentalMapper.findItemDtoByItemId(id);
    }

    // 즐찾 아이템 가져오기
    public List<Map<String, Object>> getMyBookmarkItemByStIdLimit(int id){  // 4개
        List<Map<String, Object>> bookmarkList = residenceRentalMapper.findMyBookmarkItemByStIdLimit(id);
        List<Map<String, Object>> list = new ArrayList<>();

        for (Map<String, Object> rentalItem : bookmarkList) {
            String itemName = (String) rentalItem.get("item_name");
            int limitHours = (int)rentalItem.get("limit_hours");
            int point = (int) rentalItem.get("point");
            int itemId = (int) rentalItem.get("item_id");
            Long availableQ = (Long) rentalItem.get("available_count");
            String detailCate = (String) rentalItem.get("detail_cate");
            String bigCate = (String) rentalItem.get("big_cate");
            String imgLink = residenceRentalMapper.showImageByItemId(itemId);
        
            Map<String, Object> map = new HashMap<>();
            map.put("itemName", itemName);
            map.put("limitHours", limitHours);
            map.put("itemId", itemId);
            map.put("point", point);
            map.put("availableQ", availableQ);
            map.put("detailCate", detailCate);
            map.put("bigCate", bigCate);
            map.put("imgLink", imgLink);
            list.add(map);
        }
        return list;
    }
    public List<Map<String, Object>> getMyBookmarkItemByStId(int id){  // 전체 북마크
        List<Map<String, Object>> bookmarkList = residenceRentalMapper.findMyBookmarkItemByStId(id);
        List<Map<String, Object>> list = new ArrayList<>();

        for (Map<String, Object> rentalItem : bookmarkList) {
            String itemName = (String) rentalItem.get("item_name");
            int limitHours = (int)rentalItem.get("limit_hours");
            int point = (int) rentalItem.get("point");
            int itemId = (int) rentalItem.get("item_id");
            Long availableQ = (Long) rentalItem.get("available_count");
            String detailCate = (String) rentalItem.get("detail_cate");
            String bigCate = (String) rentalItem.get("big_cate");
            String imgLink = residenceRentalMapper.showImageByItemId(itemId);

            Map<String, Object> map = new HashMap<>();
            map.put("itemName", itemName);
            map.put("limitHours", limitHours);
            map.put("itemId", itemId);
            map.put("point", point);
            map.put("availableQ", availableQ);
            map.put("detailCate", detailCate);
            map.put("bigCate", bigCate);
            map.put("imgLink", imgLink);
            list.add(map);
        }
        return list;
    }

    // 학생 대여 테이블
    public List<Map<String, Object>> getStudentRentalTableByResiStudentId(int id){
        List<Map<String, Object>> rentalList = residenceRentalMapper.findStudentRentalItemByResiStudentId(id);

        List<Map<String, Object>> list = new ArrayList<>();

        for (Map<String, Object> rentalItem : rentalList) {
            String itemName = (String) rentalItem.get("item_name");
            int limitHours = (int)rentalItem.get("limit_hours");
            int point = (int) rentalItem.get("point");
            int itemId = (int) rentalItem.get("item_id");
            int applyId = (int) rentalItem.get("apply_id");
            String status = (String) rentalItem.get("status");

            int sameItemId = residenceRentalMapper.findSameItemIdByItemName(itemName);
            String imgLink = residenceRentalMapper.findImgLinkByItemIdOne(sameItemId);
            
            // Timestamp -> LocalDateTime으로 변환
            Timestamp ts = (Timestamp) rentalItem.get("applied_at");
            LocalDateTime appliedAt = ts.toLocalDateTime();

            Map<String, Object> map = new HashMap<>();
            map.put("itemName", itemName);
            map.put("applyId", applyId);
            map.put("limitHours", limitHours);
            map.put("itemId", itemId);
            map.put("point", point);
            map.put("status", status);
            map.put("appliedAt", appliedAt);
            map.put("imgLink", imgLink);
            list.add(map);
        }
        return list;
    }
    // 학생 대여 테이블
    public List<Map<String, Object>> getStudentsPointList(){
        List<Map<String, Object>> pointList = residenceRentalMapper.findStudentsPointList();

        List<Map<String, Object>> list = new ArrayList<>();

        for (Map<String, Object> i : pointList) {
            String studentName = (String) i.get("student_name");
            String studentNumber = (String)i.get("student_number");
            int studentGrade = (int) i.get("student_grade");
            int roomNumber = (int) i.get("room_number");
            int resiStuId = (int) i.get("resi_stu_id");
            String studentMajor = (String) i.get("student_major");
            String studentPhone = (String) i.get("student_phone");
            String buildingName = (String) i.get("building_name");

            int sumPoint = residenceRentalMapper.findPointSumByResiStuId(resiStuId);

            Map<String, Object> map = new HashMap<>();
            map.put("studentName", studentName);
            map.put("studentNumber", studentNumber);
            map.put("studentGrade", studentGrade);
            map.put("roomNumber", roomNumber);
            map.put("studentMajor", studentMajor);
            map.put("studentPhone", studentPhone);
            map.put("buildingName", buildingName);
            map.put("sumPoint", sumPoint);

            list.add(map);
        }
        return list;
    }

    public List<residenceRentalItemDTO> getlItemDtoListByItemName(String name){
        return residenceRentalMapper.findlItemDtoListByItemName(name);
    }

    // 대시 보드
    public int getAllItemCount(){
        return residenceRentalMapper.findAllItemCount();
    }
    public int getRentalItemCount(){
        return residenceRentalMapper.findRentalItemCount();
    }
    public int getAllRentalCount(){
        return residenceRentalMapper.findAllRentalCount();
    }

    // 차트
    public List<Map<String, Object>> categoryItemsChart(){
        List<Map<String, Object>> list = new ArrayList<>();

        List<residenceRentalItemCategoryDTO> cateDtoList = residenceRentalMapper.findBigCateDtoList();
        for(residenceRentalItemCategoryDTO categoryDTO : cateDtoList){
            Map<String, Object> map = new HashMap<>();
            int cateCount = residenceRentalMapper.findItemCountByBigCateId(categoryDTO.getId());
            String cateName = categoryDTO.getName();
            map.put("cateName", cateName);
            map.put("cateCount", cateCount);

            list.add(map);
        }

        return list;
    }

    public int getOverdueItemsCount(){
        int overdueCount = 0;
        int onTimeCount = 0;

        List<residenceRentalItemDTO> itemDTOs = residenceRentalMapper.findRentalItemListDto();
        for(residenceRentalItemDTO itemDto : itemDTOs){
            List<LocalDateTime> appliedAtList = residenceRentalMapper.findRentalAppliedAtListByItemId(itemDto.getId());
            int limitHours = itemDto.getUsageLimitHours();
            LocalDateTime now = LocalDateTime.now();

            for (LocalDateTime appliedAt : appliedAtList) {
                LocalDateTime expectedReturnTime = appliedAt.plusHours(limitHours);
                if (expectedReturnTime.isBefore(now)) {
                    overdueCount++;
                } else {
                    onTimeCount++;
                }
            }
        }
        return overdueCount;
    }

    // 대여 가능한 물품수
    public int getAvailableCountByItemName(String name){
        return residenceRentalMapper.findAvailableCountByItemName(name);
    }

    // 반납 신청
    public void updateStatusToApplyReturnByApplyId(int id){
        residenceRentalMapper.updateStatusToApplyReturnByApplyId(id);
    }

    // 포인트
    public Map<String, Object> findResiStudentPointLogList(int residenceStudentId){
        Map<String, Object> map = new HashMap<>();
        List<residencePointLogDTO> pointLogList = residenceRentalMapper.findResiStudentPointLogDto(residenceStudentId);
        Integer sumPoint = residenceRentalMapper.findPointSumByResiStuId(residenceStudentId);
        map.put("pointLogList", pointLogList);
        map.put("sumPoint", sumPoint);
        return map;
    }

    public void createNewRentalPointLog(residencePointLogDTO residencePointLogDTO){
        residenceRentalMapper.createRentalPointLog(residencePointLogDTO);
    }

    public int getPointSumByResiStuId(int residenceStudentId){
        return residenceRentalMapper.findPointSumByResiStuId(residenceStudentId);
    }

    // 카카오 페이
    public Map<String, Object> popKakao() {
        RestTemplate rest = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "KakaoAK " + "fbf337a5e1571ba2a846c7267274cafb");                         
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("cid", cid);
        form.add("partner_order_id", "donation_001");
        form.add("partner_user_id", "anonymous_donor");
        form.add("item_name", "보증금 결제");
        form.add("quantity", "1");
        form.add("total_amount", "15000");
        form.add("vat_amount", "0");
        form.add("tax_free_amount", "0");
        form.add("approval_url", approvalUrl);
        form.add("cancel_url", cancelUrl);
        form.add("fail_url", failUrl);

        HttpEntity<MultiValueMap<String,String>> request = new HttpEntity<>(form, headers);
        ResponseEntity<Map> resp = rest.postForEntity(
            "https://kapi.kakao.com/v1/payment/ready", request, Map.class);

        return resp.getBody();
    }

    // 결제 승인
    public Map<String, Object> kakaoPayApprove(String tid, String pgToken) {
        RestTemplate rest = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "KakaoAK " + "fbf337a5e1571ba2a846c7267274cafb");
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("cid", cid);
        form.add("tid", tid);
        form.add("partner_order_id", "donation_001");
        form.add("partner_user_id", "anonymous_donor");
        form.add("pg_token", pgToken);

        HttpEntity<MultiValueMap<String,String>> request = new HttpEntity<>(form, headers);
        ResponseEntity<Map> resp = rest.postForEntity(
            "https://kapi.kakao.com/v1/payment/approve", request, Map.class);

        return resp.getBody();
    }

}

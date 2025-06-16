package com.choongang.univ.residence.rental.service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomDto;
import com.choongang.univ.residence.main.dto.ResidenceStudentDto;
import com.choongang.univ.residence.rental.dto.residenceRentalItemCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDetailedCategoryDTO;
import com.choongang.univ.residence.rental.mapper.residenceRentalMapper;

@Service
public class residenceRentalService {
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

    public int getAllItemQuantityByItemName(String name){
        return residenceRentalMapper.showAllItemQuantityByItemName(name);
    }
    public String getImageByItemId(int id){
        return residenceRentalMapper.showImageByItemId(id);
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
        return residenceRentalMapper.findImgsByitemId(itemId);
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

    // 대여 신청
    public void applyRental(int studentId, int itemId){
        int rentalAvailableItemId = residenceRentalMapper.findRentalAvailableItemIdByItemId(itemId);

        residenceRentalMapper.createApply(studentId, rentalAvailableItemId);
        residenceRentalMapper.updateStatusToApply(rentalAvailableItemId);  // 상태 '대여신청'으로 변경
    }

    // 학생 번호로 기숙사생 번호 찾기
    public ResidenceStudentDto getResidenceStudentDtoByStId(int id){
        return residenceRentalMapper.findResidenceStudentIdByStId(id);
    }

    // 학생 번호로 학생 인포 가져오기
    public StudentDto getStudentInfoByStudentId(int id){
        return residenceRentalMapper.findStudentInfoByStudentId(id);
    }

    // 학생 번호로 기숙사방 번호 가져오기
    public ResidenceRoomDto getRoomDtoByStudentId(int id){
        return residenceRentalMapper.findRoomDtoByStudentId(id);
    }

    public residenceRentalItemDTO getItemDtoByItemId(int id){
        return residenceRentalMapper.findItemDtoByItemId(id);
    }

    // 즐찾 아이템 가져오기
    public List<residenceRentalItemDTO> getMyBookmarkItemByStIdLimit(int id){  // 4개
        return residenceRentalMapper.findMyBookmarkItemByStIdLimit(id);
    }
    public List<residenceRentalItemDTO> getMyBookmarkItemByStId(int id){  // 다
        return residenceRentalMapper.findMyBookmarkItemByStId(id);
    }

    // 학생 대여 테이블
    public List<Map<String, Object>> getStudentRentalTableByResiStudentId(int id){
        List<Map<String, Object>> rentalList = residenceRentalMapper.findStudentRentalItemByResiStudentId(id);

        List<Map<String, Object>> list = new ArrayList<>();

        for (Map<String, Object> rentalItem : rentalList) {
            String itemName = (String) rentalItem.get("item_name");
            int limitHours = (int)rentalItem.get("limit_hours");
            int point = (int) rentalItem.get("point");
            String status = (String) rentalItem.get("status");
            
            // ✅ Timestamp -> LocalDateTime으로 변환
            Timestamp ts = (Timestamp) rentalItem.get("applied_at");
            LocalDateTime appliedAt = ts.toLocalDateTime();

            Map<String, Object> map = new HashMap<>();
            map.put("itemName", itemName);
            map.put("limitHours", limitHours);
            map.put("point", point);
            map.put("status", status);
            map.put("appliedAt", appliedAt);
            list.add(map);
        }
        return list;
    }

    public List<residenceRentalItemDTO> getlItemDtoListByItemName(String name){
        return residenceRentalMapper.findlItemDtoListByItemName(name);
    }

    // 대여 가능한 물품수
    public int getAvailableCountByItemName(String name){
        return residenceRentalMapper.findAvailableCountByItemName(name);
    }
}

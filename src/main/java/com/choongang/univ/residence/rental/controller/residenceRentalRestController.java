package com.choongang.univ.residence.rental.controller;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.rental.dto.rentalApplyDTO;
import com.choongang.univ.residence.rental.dto.residenceDamagedItemDTO;
import com.choongang.univ.residence.rental.dto.residenceLostItemDTO;
import com.choongang.univ.residence.rental.dto.residencePointLogDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDetailedCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceReturnRentalItemDto;
import com.choongang.univ.residence.rental.service.RentalFileService;
import com.choongang.univ.residence.rental.service.residenceRentalService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("api/residence/rental")
public class residenceRentalRestController {
    @Autowired
    private residenceRentalService residenceRentalService;
    @Autowired
    private RentalFileService rentalFileService;

    @RequestMapping("bigCategoryList")
    public List<residenceRentalItemCategoryDTO> bigCategoryList(){
        List<residenceRentalItemCategoryDTO> bigCategoryList = residenceRentalService.findAllBigCategoryNames();
        return bigCategoryList;
    }

    @RequestMapping("middleCategoryList")
    public List<residenceRentalItemDetailedCategoryDTO> middleCategoryList(){
        List<residenceRentalItemDetailedCategoryDTO> middleCategoryList = residenceRentalService.findAllMiddleCategoryNames();
        return middleCategoryList;
    }

    @RequestMapping("middleCategoryListByBigCategory")
    public List<residenceRentalItemDetailedCategoryDTO> middleCategoryListByBigCategory(@RequestParam("id")int id){
        return residenceRentalService.getMiddleCategoryByBigCategoryId(id);
    }
    @RequestMapping("modelCategoryListByMiddleCategory")
    public List<residenceRentalItemDTO> modelCategoryListByMiddleCategory(@RequestParam("id")int id){
        List<residenceRentalItemDTO> rentalItemDTOList = residenceRentalService.getModelCategoryByMiddleCategoryId(id);
        return rentalItemDTOList;
    }

    // @RequestMapping("renderAllItemList")
    // public List<Map<String, Object>> renderAllItemList(){
    //     List<Map<String, Object>> mapList = new ArrayList<>();
    //     return mapList;
    // }

    @RequestMapping("renderItemListInAdminMain")
    public Map<String, Object> renderItemListInAdminMain(
        @RequestParam(value = "categoryId", required = false) Integer categoryId,
        @RequestParam(value = "page", defaultValue = "1") int page,
        @RequestParam(value = "size", defaultValue = "10") int size
    ){
        List<residenceRentalItemDTO> itemList;
        if (categoryId != null) {
            itemList = residenceRentalService.getRentalItemDtoListByBigCateId(categoryId);
        } else {
            itemList = residenceRentalService.getAllItemList();
        }

        // 페이징을 위한 start, end index 계산 (1-based page)
        int start = (page - 1) * size;
        int end = Math.min(start + size, itemList.size());

        // 요청 페이지에 해당하는 서브리스트
        List<residenceRentalItemDTO> pagedList = new ArrayList<>();
        if (start < itemList.size()) {
            pagedList = itemList.subList(start, end);
        }

        // 변환 후 결과 리스트
        List<Map<String, Object>> list = new ArrayList<>();

        for(residenceRentalItemDTO i : pagedList){
            List<residenceRentalItemDTO> waitApproveDtoList = residenceRentalService.getItemDtoWhereWaitForApproveByItemId(i.getId());


            Map<String, Object> map = new HashMap<>();
            residenceRentalItemCategoryDTO bigCateDto = residenceRentalService.getCategoryByDetailedCateId(i.getDetailedCategoryId());
            residenceRentalItemDetailedCategoryDTO detailCateDto = residenceRentalService.getDetailCateDtoByDetailedCateId(i.getDetailedCategoryId());

            map.put("bigCate", bigCateDto.getName());
            map.put("detailCate", detailCateDto.getName());
            map.put("itemCount", residenceRentalService.getRegisterCountByItemName(i.getName()));
            map.put("itemDto", i);
            map.put("waitApproveDtoList", waitApproveDtoList);

            list.add(map);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("items", list);
        result.put("totalCount", itemList.size());  // 전체 아이템 수(페이징 전)
        return result;
    }
    // 작은표 리스트
    @RequestMapping("renderItemInfo")
    public List<Map<String, Object>> renderItemInfo(@RequestParam("name")String name){
        List<Map<String, Object>> list = new ArrayList<>();
        List<residenceRentalItemDTO> itemList = residenceRentalService.getlItemDtoListByItemName(name);
        for(residenceRentalItemDTO itemDto : itemList){
            Map<String, Object> map = new HashMap<>();
            // 마지막 대여 기록
            rentalApplyDTO rentalApplyDTO = residenceRentalService.getLastRentalAtByItemId(itemDto.getId());
            if(rentalApplyDTO != null){
                LocalDateTime rentalRecord = rentalApplyDTO.getCreatedAt();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                residenceReturnRentalItemDto returnDto = residenceRentalService.getLastReturnAtByApplyId(rentalApplyDTO.getId());

                Integer applyId = residenceRentalService.getRecentApplyIdByItemId(itemDto.getId());
                if(applyId != null){
                    map.put("applyId", applyId);
                }

                // 마지막 수리 기록
                residenceDamagedItemDTO damagedItemDTO = residenceRentalService.getLastRepairAtByApplyId(rentalApplyDTO.getId());
                if(damagedItemDTO != null){
                    LocalDateTime damageRecord = damagedItemDTO.getCreatedAt();
                    map.put("damageRecord", damageRecord.format(formatter));
                }

                // 분실 기록
                residenceLostItemDTO lostItemDTO = residenceRentalService.getLastLostAtByRentalId(rentalApplyDTO.getId());
                if(lostItemDTO != null){
                    LocalDateTime lostRecord = lostItemDTO.getCreatedAt();
                    map.put("lostRecord", lostRecord.format(formatter));
                }

                if(returnDto != null){
                    LocalDateTime returnRecord = returnDto.getCreatedAt();
                    map.put("returnRecord", returnRecord.format(formatter));
                }
                if (rentalRecord != null) {
                    map.put("rentalRecord", rentalRecord.format(formatter));
                }
            } else {
                map.put("rentalRecord", "noRecord");
            }
            map.put("itemDto", itemDto);
            list.add(map);
        }
        return list;
    }

    @RequestMapping("renderStudentPointTable")
    public List<Map<String, Object>> renderStudentPointTable(){
       List<Map<String, Object>> list = residenceRentalService.getStudentsPointList();
       return list;
    }

    @RequestMapping("renderRequestTable")
    public List<Map<String, Object>> renderRequestTable(){
        return residenceRentalService.getRequestRentalItemList();
    }

    // 대여 승인
    @RequestMapping("approveRental")
    public Map<String, Object> approveRental(@RequestParam("itemId")int itemId){
        int applyId = residenceRentalService.getRecentApplyIdByItemId(itemId);
        residenceRentalService.updateStatusToRentalByItemId(applyId);
        Map<String, Object> map = new HashMap<>();
        map.put("result", "success");
        return map;
    }
    // 반납 승인
    // @RequestMapping("approveReturn")
    // public Map<String, Object> approveReturn(
    //         @RequestParam("applyId") int applyId,
    //         @RequestParam(value = "status", required = false) String status,
    //         @RequestParam(value = "damageDetail", required = false) String damageDetail) {

    //     // 대여 가능으로 상태 변경
    //     residenceRentalService.updateStatusToAvailableByapplyId(applyId);
    //     // 반납 테이블 기록
    //     residenceRentalService.addReturnTable(applyId);
    //     Map<String, Object> map = new HashMap<>();
    //     map.put("result", "success");
    //     return map;
    // }

    @RequestMapping("approveDamaged")
    public Map<String, Object> approveDamaged(
        @RequestParam("applyId") int applyId,
        @RequestParam(value = "status", required = false) String status,
        @RequestParam(value = "damageDetail", required = false) String damageDetail,
        @RequestParam(value = "damageImage", required = false) MultipartFile damageImage
    ){
        Map<String, Object> map = new HashMap<>();
        try {
            // 상태 변경
            residenceRentalService.updateStatusToFixingByApplyId(applyId);

            // 파손 DTO 생성
            residenceDamagedItemDTO damagedItemDTO = new residenceDamagedItemDTO();
            damagedItemDTO.setDamagedMemo(damageDetail);

            // 이미지 저장 (서비스 호출)
            if (damageImage != null && !damageImage.isEmpty()) {
                String savedImagePath = rentalFileService.saveDamageImage(damageImage, applyId);
                damagedItemDTO.setImgLink(savedImagePath);
            }
            damagedItemDTO.setApplyId(applyId);
            residenceRentalService.createDamagedItem(damagedItemDTO);

            map.put("result", "success");
        } catch (Exception e) {
            e.printStackTrace();
            map.put("result", "fail");
        }
        return map;
    }
    

    // 반납 승인 테이블
    @RequestMapping("renderReturnRequestTable")
    public List<Map<String, Object>> renderReturnRequestTable(){
        return residenceRentalService.getRequestReturnItemList();
    }

    // 물품 반납 처리
    @RequestMapping("returnItemAndSetStatusToAvailable")
    public Map<String, Object> returnItemAndSetStatusToAvailable(@RequestParam("applyId")int applyId
        ){
        residenceRentalService.returnItemAndUpdateStatusToAvailable(applyId);
        Map<String, Object> map = new HashMap<>();
        map.put("result", "success");
        return map;
    }

    // 물품 삭제
    @RequestMapping("deleteItem")
    public Map<String, Object> deleteItem(@RequestParam("itemId")int itemId){
        residenceRentalService.deleteItem(itemId);
        Map<String, Object> map = new HashMap<>();
        map.put("result", "success");
        return map;
    }

    // 분실물 테이블
    @RequestMapping("renderLostItemTable")
    public List<Map<String, Object>> renderLostItemTable(){
        return residenceRentalService.findLostItemList();
    }

    // 분실 물품 찾
    @RequestMapping("findLostItem")
    public Map<String, Object> findLostItem(@RequestParam("itemId") int itemId){
        // 포인트 반환
        residenceRentalItemDTO itemDTO = residenceRentalService.getItemDtoByItemId(itemId);
        residencePointLogDTO pointLogDTO = new residencePointLogDTO();
        String itemName = itemDTO.getName();
        int amount = itemDTO.getRequiredPoint();
        int resiStuId = residenceRentalService.getResiStuIdByLostItemId(itemId);

        System.out.println("itemId:"+itemId);
        System.out.println("resiStuId:"+resiStuId);

        pointLogDTO.setAmount(amount*2);
        pointLogDTO.setReason("(분실물 회수) "+itemName);
        pointLogDTO.setResidenceStudentId(resiStuId);
        residenceRentalService.createNewRentalPointLog(pointLogDTO);

        // 대여 가능으로
        residenceRentalService.updateStatusToAvailableByItemId(itemId);

        Map<String, Object> map = new HashMap<>();
        map.put("result", "success");
        return map;
    }

    // 수리 중 테이블
    @RequestMapping("renderRepairItemTable")
    public List<Map<String, Object>> renderRepairItemTable(){
        List<Map<String, Object>> repairItemList = residenceRentalService.findRepairItemList();
        return repairItemList;
    }

    // 수리 완료
    @RequestMapping("approveRepair")
    public Map<String, Object> approveRepair(
        @RequestParam("applyId") int applyId, @RequestParam("repairCost") Integer repairCost, @RequestParam("repairDetail") String repairDetail
    ){
        residenceDamagedItemDTO damagedItemDTO = new residenceDamagedItemDTO();

        damagedItemDTO.setApplyId(applyId);
        damagedItemDTO.setRepairPrice(repairCost);
        damagedItemDTO.setRepairMemo(repairDetail);
        residenceRentalService.updateDamagedInfo(damagedItemDTO);

        int itemId = residenceRentalService.getItemIdByApplyId(applyId);

        residenceRentalService.updateStatusToAvailableByItemId(itemId);

        Map<String, Object> map = new HashMap<>();
        map.put("result", "success");
        return map;
    }

    // 전체 물품 대여 현황 및 내역
    @RequestMapping("renderRentalItemRecordTable")
    public List<Map<String, Object>> renderRentalItemRecordTable(){
        return residenceRentalService.findAllRentalRecordList();
    }

    // 수리 내용 @@@@@@@@@@@@@@@@@@@@
    @RequestMapping("detailRepairInfo")
    public residenceDamagedItemDTO detailRepairInfo(@RequestParam("itemId")int itemId){
        int applyId = residenceRentalService.getRecentApplyIdByItemId(itemId);
        residenceDamagedItemDTO damagedItemDTO = residenceRentalService.getDamagedItemDtoByApplyId(applyId);
        System.out.println(damagedItemDTO);
        
        return damagedItemDTO;
    }

    // 카테고리 중복 확인
    @RequestMapping("existSameCategory")
    public Map<String, Object> existSameCategory(@RequestParam("middleCategoryInput")String middleCategoryInput){
        Map<String, Object> map = new HashMap<>();
        if(residenceRentalService.existSameMiddleCate(middleCategoryInput)){
            map.put("result", "exist");
        }else{
            map.put("result", "can");
        }
        return map;
    }

    // 차트
    @RequestMapping("renderCategoryItemsChart")
    public List<Map<String, Object>> renderCategoryItemsChart(){
        return residenceRentalService.categoryItemsChart();
    }

    @RequestMapping("getBuildings")
    public List<Map<String, Object>> getBuildings(){
        List<Map<String, Object>> list = new ArrayList<>();
        List<ResidenceBuildingDto> buildingDtoList = residenceRentalService.getBuildings();
        for(ResidenceBuildingDto buildingDto : buildingDtoList){
            Map<String, Object> map = new HashMap<>();
            String buildingName = buildingDto.getName();
            int buildingId = buildingDto.getId();
            map.put("buildingName", buildingName);
            map.put("buildingId", buildingId);
            list.add(map);
        }

        return list;
    }
}

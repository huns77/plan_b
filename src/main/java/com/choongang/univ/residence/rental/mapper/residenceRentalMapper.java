package com.choongang.univ.residence.rental.mapper;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomDto;
import com.choongang.univ.residence.main.dto.ResidenceStudentDto;
import com.choongang.univ.residence.rental.dto.rentalApplyDTO;
import com.choongang.univ.residence.rental.dto.residenceDamagedItemDTO;
import com.choongang.univ.residence.rental.dto.residenceLostItemDTO;
import com.choongang.univ.residence.rental.dto.residencePointLogDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDetailedCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemImageDTO;
import com.choongang.univ.residence.rental.dto.residenceReturnRentalItemDto;

@Mapper
public interface residenceRentalMapper {
    // 대분류 리스트 불러오기
    public List<residenceRentalItemCategoryDTO> findAllBigCategoryNames();

    // 중분류 저장
    public void saveMiddleCategory(residenceRentalItemDetailedCategoryDTO rentalItemDetailedCategoryDTO);

    // 중분류 전체 리스트 불러오기
    public List<residenceRentalItemDetailedCategoryDTO> findAllMiddleCategoryNames();

    // 대분류에 따른 중분류 리스트 불러오기
    public List<residenceRentalItemDetailedCategoryDTO> findMiddleCategoryByBigCategoryId(int id);

    // 물품 등록
    public void registerRentalItem(residenceRentalItemDTO rentalItemDTO);

    // 물품 상세 이름 등록
    public void createDetailedItem(@Param("itemId")int itemId, @Param("name")String name);

    public List<residenceRentalItemDTO> findModelCategoryByMiddleCategoryId(int id);

    // 사진 저장
    public void saveRentalImage(residenceRentalItemImageDTO dto);

    // 분실물 목록
    public List<Map<String, Object>> findLostItemList();

    // 대여중 몇개?
    public int countInUseRentalItemByStudentId(int id);
    public int countAllRentalItemByStudentId(int id);

    // 언제 마지막 대여?
    public rentalApplyDTO findLastRentalAtByItemId(int itemId);
    // 반납은 그럼?
    public residenceReturnRentalItemDto findLastReturnAtByApplyId(int applyId);

    // 물품 목록 전체 불러오기
    public List<residenceRentalItemDTO> showAllItemList();
    public int showAllItemQuantityByItemName(String name);
    public String showImageByItemId(int id);
    // 카테고리 물품
    public List<residenceRentalItemDTO> showCategoryItemList(int itemId);
    // 큰 카테고리에 작은 카테고리 불러오기
    public List<String> findCategoryListByBigCateId(int id);

    // 수리중 리스트
    public List<Map<String, Object>> findRepairItemList();

    // 수리 완료
    public void updateDamagedInfo(residenceDamagedItemDTO damagedItemDTO);

    // 전체 대여 목록 불러오기
    public List<Map<String, Object>> findAllRentalRecordList();


    // 물품 디테일 페이지
    public residenceRentalItemDTO findRentalItemDtoByItemId(int id);
    public String findMiddleCategoryByItemId(int id);
    public String findBigCategoryItemId(int id);
    public List<String> findImgsByitemId(int id);

    // 작은카테로 큰카테 찾기
    public residenceRentalItemCategoryDTO findCategoryByDetailedCateId(int id);
    public residenceRentalItemDetailedCategoryDTO findDetailCateDtoByDetailedCateId(int id);

    public int findRegisterCountByItemName(String name);

    public List<residenceRentalItemDTO> findRentalItemDtoListByBigCateId(int categoryId);

    // 즐찾 여부
    public int isStudentLikeItemOrNot(@Param("studentId")int studentId, @Param("itemId")int itemId);
    // 즐찾 추가
    public void addBookmark(@Param("studentId")int studentId, @Param("itemId")int itemId);
    // 즐찾 취소
    public void cancleBookmark(@Param("studentId")int studentId, @Param("itemId")int itemId);

    // 대여 신청
    public void createApply(@Param("residenceStudentId")int residenceStudentId, @Param("itemId")int itemId);
    public void updateStatusToApply(int id);

    // 반납 임박 
    public List<Map<String, Object>> findHaveToQuickReturnItemByResiStuId(int studentId);

    public int findApplyIdByDamagedItemId(int itemId);

    public void updateStatusToAvailableByItemId(int id);

    // 요청 테이블
    public List<Map<String, Object>> findRequestRentalItemList();
    // 반납 요청 테이블
    public List<Map<String, Object>> findRequestReturnItemList();

    // 신청 취소
    public void cancleRentalByApplyId(int id);

    // 분실 신고
    public void setRentalItemStatusToLost(int id);
    public void reportLostItemByApplyId(int rentalId);


    // 대여중
    public void updateStatusToRentalByItemId(int id);
    public void updateStatusToAvailableByapplyId(int id);
    // 반납
    public void addReturnTable(int applyId);

    // 최근 수리 내역
    public residenceDamagedItemDTO findLastRepairAtByApplyId(int applyId);
    // 최근 분실 내역
    public residenceLostItemDTO findLastLostAtByRentalId(int rentalId);

    // 수리중 넘기기
    public void updateStatusToFixingByApplyId(int id);
    public void createDamagedItem(residenceDamagedItemDTO residenceDamagedItemDTO);

    public List<residenceRentalItemDTO> findlItemDtoListByItemName(String name);

    public int findItemIdByApplyId(int id);

    // 물품 삭제
    public void deleteItemByItemId(int id);

    //분실물 dto itemId로 최근꺼 하나 가져오기
    public Integer findRecentApplyIdByItemId(int id);
    public residenceDamagedItemDTO findDamagedItemDtoByApplyId(int applyId);

    //신청중인애들
    public List<residenceRentalItemDTO> findRentalItemDtoListWhereWaitForApprove();
    public List<residenceRentalItemDTO> findItemDtoWhereWaitForApproveByItemId(int id);

    // 학생번호로 기숙사생 번호 찾기
    public ResidenceStudentDto findResidenceStudentIdByStId(int studentId);

    // 학생번호로 인포 가져오기
    public StudentDto findStudentInfoByStudentId(int id);

    // 학생번호로 기숙사생 방정보 불러오기
    public ResidenceRoomDto findRoomDtoByStudentId(int id);

    //즐찾 가져오기
    public List<Map<String, Object>> findMyBookmarkItemByStIdLimit(int studentId);  // 4개만
    public List<Map<String, Object>> findMyBookmarkItemByStId(int studentId);  // 전부

    public void updateStatusToApplyReturnByApplyId(int id);

    // 학생 대여중 테이블
    public List<Map<String, Object>> findStudentRentalItemByResiStudentId(int residenceStudentId);

    // 대여 가능한 물품수
    public int findAvailableCountByItemName(String name);

    public residenceRentalItemDTO findItemDtoByItemId(int id);

    // 대여 가능 물픔 번호
    public int findRentalAvailableItemIdByItemIdForUpdate(int id);

    // 이름으로 이미지 불러오기
    public List<String> findImgLinkListByItemId(int itemId); // 전체
    public String findImgLinkByItemIdOne(int itemId); // 대표
    public int findSameItemIdByItemName(String name);
    public int findSameNameIdByItemId(int id);


    //물품 삭제시 id 넘기기
    public int findItemCountByItemId(int itemId);
    public void updateImagesItemIdWhenDeleteItem(int itemId);
    public Integer findItemImageExistByItemId(int itemId);

    // 중복 카테고리 있는지
    public int countExistSameMiddleCategory(String name);

    // 대시보드
    public int findAllItemCount();
    public int findRentalItemCount();
    public int findAllRentalCount();
    public List<LocalDateTime> findRentalAppliedAtListByItemId(int itemId);
    public List<residenceRentalItemDTO> findRentalItemListDto();
    // 차트
    public List<residenceRentalItemCategoryDTO> findBigCateDtoList();
    public int findItemCountByBigCateId(int categoryId);

    // 건물
    public List<ResidenceBuildingDto> findBuildings();

    // 포인트
    public void createRentalPointLog(residencePointLogDTO residencePointLogDTO);
    public List<residencePointLogDTO> findResiStudentPointLogDto(int residenceStudentId);
    public Integer findPointSumByResiStuId(int residenceStudentId);

    public residenceRentalItemDTO findItemDtoByApplyId(int id);
    public int findResiStuIdByApplyId(int id);

    public int findResiStuIdByLostItemId(@Param("itemId")int itemId);

    public LocalDateTime findRentalCreatedTimeByApplyId(int id);

    public List<Map<String, Object>> findStudentsPointList();
}

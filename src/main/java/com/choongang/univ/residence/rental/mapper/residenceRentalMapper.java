package com.choongang.univ.residence.rental.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.residence.rental.dto.residenceRentalItemCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDetailedCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemImageDTO;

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

    // 물품 목록 전체 불러오기
    public List<residenceRentalItemDTO> showAllItemList();
    public int showAllItemQuantityByItemName(String name);
    public String showImageByItemId(int id);
    // 카테고리 물품
    public List<residenceRentalItemDTO> showCategoryItemList(int itemId);
    // 큰 카테고리에 작은 카테고리 불러오기
    public List<String> findCategoryListByBigCateId(int id);


    // 물품 디테일 페이지
    public residenceRentalItemDTO findRentalItemDtoByItemId(int id);
    public String findMiddleCategoryByItemId(int id);
    public String findBigCategoryItemId(int id);
    public List<String> findImgsByitemId(int id);

    // 즐찾 여부
    public int isStudentLikeItemOrNot(@Param("studentId")int studentId, @Param("itemId")int itemId);
    // 즐찾 추가
    public void addBookmark(@Param("studentId")int studentId, @Param("itemId")int itemId);
    // 즐찾 취소
    public void cancleBookmark(@Param("studentId")int studentId, @Param("itemId")int itemId);
}

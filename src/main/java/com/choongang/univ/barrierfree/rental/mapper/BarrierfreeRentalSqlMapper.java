package com.choongang.univ.barrierfree.rental.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.barrierfree.rental.dto.BfRentalDisabilityTypeRatioDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalEquipmentCategoryDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalEquipmentDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalMonthlyRentalDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalMyPenaltyHistoryDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalMyRentalHistoryDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalPenaltyRecordDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalRentalRecordDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalTopDevicesByRental;
import com.choongang.univ.barrierfree.rental.dto.BfRentalTopStudentsByRental;
import com.choongang.univ.barrierfree.rental.dto.BfRentalYearlyRentalDto;

@Mapper
public interface BarrierfreeRentalSqlMapper {
    public List<BfRentalEquipmentDto> findAllEquipment();

    public List<Map<String, Object>> findGroupedEquipmentByDisability();

    public List<BfRentalEquipmentCategoryDto> findAllCategories();

    public List<Map<String,Object>> findEquipmentsByCategoryWithType(int categoryId);

    public List<Map<String,Object>> findEquipmentsByDisabledType(int disabledId);

    public List<Map<String, Object>> selectAllEquipments();

    public List<Map<String, Object>> selectByCategoryId(int categoryId);

    public void insertEquiupment(BfRentalEquipmentDto params);

    public Map<String, Object> findDetailByEquipmentId(int equipmentId);

    public List<Map<String, Object>> selectReviewByEquipmentId(int equipmentId);

    public void insertRentalRecord(@Param("equipmentId") int equipmentId, @Param("studentId") int studentId);
    
    public List<BfRentalMyRentalHistoryDto> findMyRentalList(@Param("studentId") int studentId);
    
    public List<BfRentalMyPenaltyHistoryDto> findMyPenaltyList(@Param("studentId") int studentId);
    
    public void insertReview(@Param("rentalId") int rentalId, @Param("content") String content, @Param("rate") int rate);

    public List<Map<String, Object>> findCurrentRentalList();
    
    public void updateReturnedAt(@Param("rentalId") int rentalId);

    public List<Map<String, Object>> findCurrentRentalStudentList();

    public List<Map<String, Object>> findPenaltytList();

    public BfRentalRentalRecordDto findRentalRecordByRentalId(@Param("rentalId") int rentalId);

    public int countPenaltyByStudentId(@Param("studentId") int studentId);

    public void insertPenaltyRecord(BfRentalPenaltyRecordDto bfRentalPenaltyRecordDto);

    public void updatePhoto(@Param("equipmentId") Integer equipmentId, @Param("photo") String photo);

    public List<Map<String, Object>> findAllRentalList(Map<String, Object> params);

    public int findRentalCount();

    // 통계
    public int findTotalRentalCount();
    public int findTotalStudentCount();
    public int findTotalDeviceCount();
    public int findTotalOverdueCount();
    public List<BfRentalMonthlyRentalDto> findMonthlyRentalStats();
    public List<BfRentalYearlyRentalDto> findYearlyRentalStats();
    public List<BfRentalDisabilityTypeRatioDto> findDisabilityTypeRatio();
    public List<BfRentalTopStudentsByRental> findTopStudentsByRental();
    public List<BfRentalTopDevicesByRental> findTopDevicesByRental();


}

package com.choongang.univ.barrierfree.rental.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.barrierfree.rental.dto.BfRentalEquipmentCategoryDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalEquipmentDto;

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
}

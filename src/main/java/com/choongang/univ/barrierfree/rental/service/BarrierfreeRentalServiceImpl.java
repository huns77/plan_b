package com.choongang.univ.barrierfree.rental.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.barrierfree.rental.dto.BfRentalEquipmentCategoryDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalEquipmentDto;
import com.choongang.univ.barrierfree.rental.mapper.BarrierfreeRentalSqlMapper;

@Service
public class BarrierfreeRentalServiceImpl {
    @Autowired
    private BarrierfreeRentalSqlMapper barrierfreeRentalSqlMapper;

    // 카테고리별 리스트 가져오기
    public List<Map<String, Object>> getGroupedEquipmentListByCategory() {
        return barrierfreeRentalSqlMapper.findGroupedEquipmentByDisability();
    }


    // 모든 장비 리스트 가져오기
    public List<Map<String,Object>> getAllEquipmentList() {
        List<Map<String,Object>> dataList = new ArrayList<>();
        List<BfRentalEquipmentDto> equipmentList = barrierfreeRentalSqlMapper.findAllEquipment();

        // for문 돌리기
        for(BfRentalEquipmentDto bfRentalEquipmentDto: equipmentList) {
            Map<String, Object> map = new HashMap<>();
            map.put("bfRentalEquipmentDto", bfRentalEquipmentDto);

            dataList.add(map);
        }

        return dataList;
    }

    // 카테고리 가져오기
    public List<BfRentalEquipmentCategoryDto> findAllCategories() {
        return barrierfreeRentalSqlMapper.findAllCategories();
    }

}

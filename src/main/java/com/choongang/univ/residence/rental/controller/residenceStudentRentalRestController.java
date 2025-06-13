package com.choongang.univ.residence.rental.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.residence.rental.dto.residenceRentalItemDTO;
import com.choongang.univ.residence.rental.service.residenceRentalService;

@RestController
@RequestMapping("api/residence/student/rental")
public class residenceStudentRentalRestController {
    @Autowired
    private residenceRentalService residenceRentalService;

    @RequestMapping("renderAllItemList")
    public List<Map<String, Object>> renderAllItemList(){
        List<Map<String, Object>> mapList = new ArrayList<>();
        // 사진, 포인트, 상태, 사용 가능 시간

        List<residenceRentalItemDTO> itemList = residenceRentalService.getAllItemList();
        for(residenceRentalItemDTO item : itemList){
            Map<String, Object> map = new HashMap<>();
            int itemQ = residenceRentalService.getAllItemQuantityByItemName(item.getName());
            String imgLink = residenceRentalService.getImageByItemId(item.getId());
            map.put("itemQ", itemQ);
            map.put("imgLink", imgLink);
            map.put("itemName", item.getName());
            map.put("limitHours", item.getUsageLimitHours());
            map.put("point", item.getRequiredPoint());
            map.put("itemId", item.getId());
            mapList.add(map);
        }

        return mapList;
    }

    @RequestMapping("detailedItem")
    public Map<String, Object> detailedItem(@RequestParam("itemId")int itemId){
        Map<String, Object> itemInfo = residenceRentalService.getItemWithCategoriesByItemId(itemId);

        return itemInfo;
    }
    @RequestMapping("imageInfo")
    public List<String> imageInfo(@RequestParam("itemId")int itemId){
        return residenceRentalService.getImgsByitemId(itemId);
    }

}

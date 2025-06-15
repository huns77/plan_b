package com.choongang.univ.residence.rental.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDTO;
import com.choongang.univ.residence.rental.service.residenceRentalService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/residence/student/rental")
public class residenceStudentRentalRestController {
    @Autowired
    private residenceRentalService residenceRentalService;

    @RequestMapping("renderAllItemList")
    public List<Map<String, Object>> renderAllItemList(HttpSession session){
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
            StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
            Boolean studentLikeItem = residenceRentalService.isStudentLikeItem(studentDto.getId(), item.getId());
            map.put("studentLikeItem", studentLikeItem);

            System.out.println();
            mapList.add(map);
        }

        return mapList;
    }

    @RequestMapping("itemCategoryPage")
    public List<Map<String, Object>> itemCategoryPage(HttpSession session, @RequestParam("itemId") int itemId){
        List<Map<String, Object>> mapList = new ArrayList<>();
        // 사진, 포인트, 상태, 사용 가능 시간
        List<residenceRentalItemDTO> itemList = residenceRentalService.getCategoryItemList(itemId);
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
            StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
            Boolean studentLikeItem = residenceRentalService.isStudentLikeItem(studentDto.getId(), item.getId());
            map.put("studentLikeItem", studentLikeItem);
            mapList.add(map);
            List<String> cateList = residenceRentalService.getCategoryListByBigCateId(itemId);
            map.put("cateList", cateList);
        }

        return mapList;
    }

    @RequestMapping("detailedItem")
    public Map<String, Object> detailedItem(HttpSession session, @RequestParam("itemId")int itemId){
        Map<String, Object> itemInfo = residenceRentalService.getItemWithCategoriesByItemId(itemId);
        if(session!=null){
            StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
            Boolean studentLikeItem = residenceRentalService.isStudentLikeItem(studentDto.getId(), itemId);
            itemInfo.put("studentLikeItem", studentLikeItem);
        }

        return itemInfo;
    }
    @RequestMapping("imageInfo")
    public List<String> imageInfo(@RequestParam("itemId")int itemId){
        return residenceRentalService.getImgsByitemId(itemId);
    }

    @RequestMapping("likeRentalItem")
    public Map<String, Object> likeRentalItem(HttpSession session, @RequestParam("itemId") int itemId){
        Map<String, Object> map = new HashMap<>();
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        
        if(studentDto == null){
            map.put("result", false);
        }else{
            int studentId = studentDto.getId();
            boolean isStudentLikeItem = residenceRentalService.isStudentLikeItem(studentId, itemId);
            if(isStudentLikeItem){
                map.put("result", "unlike");
                residenceRentalService.cancleBookmark(studentId, itemId);
            }else{
                map.put("result", "like");
                residenceRentalService.addBookmark(studentId, itemId);
            }
        }
        return map;
    }
}

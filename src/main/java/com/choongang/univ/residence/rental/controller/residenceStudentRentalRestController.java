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
import com.choongang.univ.residence.main.dto.ResidenceStudentDto;
import com.choongang.univ.residence.rental.dto.residenceRentalItemCategoryDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDetailedCategoryDTO;
import com.choongang.univ.residence.rental.service.residenceRentalService;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/residence/student/rental")
public class residenceStudentRentalRestController {
    @Autowired
    private residenceRentalService residenceRentalService;

    @RequestMapping("renderAllItemList")
    public List<Map<String, Object>> renderAllItemList(HttpSession session,
        @RequestParam(value = "categoryId", required = false) Integer categoryId,
        @RequestParam(value = "onlyAvailable", required = false, defaultValue = "false") boolean onlyAvailable
    ){
        List<Map<String, Object>> mapList = new ArrayList<>();
        // 사진, 포인트, 상태, 사용 가능 시간

        List<residenceRentalItemDTO> itemList;
        if (categoryId != null) {
            itemList = residenceRentalService.getRentalItemDtoListByBigCateId(categoryId);
        } else {
            itemList = residenceRentalService.getAllItemList();
        }

        for(residenceRentalItemDTO item : itemList){
            int availableQuantity = residenceRentalService.getAvailableCountByItemName(item.getName());
        
            if (onlyAvailable && availableQuantity == 0) continue;

            Map<String, Object> map = new HashMap<>();
            int itemQ = residenceRentalService.getAllItemQuantityByItemName(item.getName());
            String imgLink = residenceRentalService.getImageByItemId(item.getId());
            availableQuantity = residenceRentalService.getAvailableCountByItemName(item.getName());

            residenceRentalItemDetailedCategoryDTO detileCate = residenceRentalService.getDetailCateDtoByDetailedCateId(item.getDetailedCategoryId());
            residenceRentalItemCategoryDTO categoryDTO = residenceRentalService.getCategoryByDetailedCateId(detileCate.getId());

            map.put("availableQ", availableQuantity);
            map.put("itemQ", itemQ);
            map.put("imgLink", imgLink);
            map.put("itemName", item.getName());
            map.put("limitHours", item.getUsageLimitHours());
            map.put("point", item.getRequiredPoint());
            map.put("itemId", item.getId());
            map.put("detailCate", detileCate.getName());
            map.put("bigCate", categoryDTO.getName());
            map.put("description", item.getUserGuide());
            
            StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
            if(studentDto != null){
                Boolean studentLikeItem = residenceRentalService.isStudentLikeItem(studentDto.getId(), item.getId());
                map.put("studentLikeItem", studentLikeItem);
            }else{
                map.put("login", "fail");
            }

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
            int availableQuantity = residenceRentalService.getAvailableCountByItemName(item.getName());
            map.put("availableQ", availableQuantity);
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
            if(studentDto != null){
                int sameId = residenceRentalService.getSameNameIdByItemId(itemId);
                Boolean studentLikeItem = residenceRentalService.isStudentLikeItem(studentDto.getId(), sameId);
                itemInfo.put("studentLikeItem", studentLikeItem);
    
                residenceRentalItemDTO itemDto = residenceRentalService.getItemDtoByItemId(itemId);
                int availableQuantity = residenceRentalService.getAvailableCountByItemName(itemDto.getName());
                itemInfo.put("availableQ", availableQuantity);
            }else{
                itemInfo.put("login", "fail");
            }
        }else{
            itemInfo.put("login", "fail");
        }

        String img = residenceRentalService.findImageOne(itemId);
        itemInfo.put("imgLink", img);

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
            ResidenceStudentDto residenceStudentDto = residenceRentalService.getResidenceStudentDtoByStId(studentDto.getId());
            if(residenceStudentDto == null){
                map.put("result", false);
            }else{
                int studentId = studentDto.getId();
                int sameItemId = residenceRentalService.getSameNameIdByItemId(itemId);
                boolean isStudentLikeItem = residenceRentalService.isStudentLikeItem(studentId, sameItemId);
                if(isStudentLikeItem){
                    map.put("result", "unlike");
                    residenceRentalService.cancleBookmark(studentId, itemId);
                }else{
                    map.put("result", "like");
                    residenceRentalService.addBookmark(studentId, itemId);
                }
            }
        }
        return map;
    }

    @RequestMapping("mypointLogs")
    public Map<String, Object> mypointLogs(HttpSession session){
        Map<String, Object> map = new HashMap<>();

        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto != null){
            ResidenceStudentDto residenceStudentDto = residenceRentalService.getResidenceStudentDtoByStId(studentDto.getId());
            if(residenceStudentDto != null){
                int resiStudentId = residenceStudentDto.getId();
                return residenceRentalService.findResiStudentPointLogList(resiStudentId);
            }else{
                map.put("result", "noResiStudent");
                return map;
            }
        }else{
            map.put("result", "loginfail");
            return map;
        }
    }

    @RequestMapping("rentalApply")
    public Map<String, Object> rentalApply(HttpSession session, @RequestParam("itemId") int itemId){
        Map<String, Object> map = new HashMap<>();
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto != null){
            ResidenceStudentDto residenceStudentDto = residenceRentalService.getResidenceStudentDtoByStId(studentDto.getId());
            if(residenceStudentDto != null){
                residenceRentalService.applyRental(residenceStudentDto.getId(), itemId); // 기숙사생 번호
                map.put("result", "applyComplete");
            }else{
                map.put("result", "notResidenceStudent");
            }
        }else{
            map.put("result", "notStudent");
        }
        

        return map;
    }

    @RequestMapping("categories")
    public List<residenceRentalItemCategoryDTO> categories(){
        List<residenceRentalItemCategoryDTO> categoryDTOs = residenceRentalService.findAllBigCategoryNames();
        return categoryDTOs;
    }

    @RequestMapping("renderMyPageInfo")
    public Map<String, Object> renderMyPageInfo(HttpSession session){
        Map<String, Object> map = new HashMap<>();
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto != null){
            ResidenceStudentDto residenceStudentDto = residenceRentalService.getResidenceStudentDtoByStId(studentDto.getId());
            if(residenceStudentDto != null){ //기숙사 학생인 경우
                StudentDto studentInfo = residenceRentalService.getStudentInfoByStudentId(studentDto.getId());
                int inUseItemCount = residenceRentalService.countInUseRentalItemByStudentId(studentDto.getId());
                int allMyItemCount = residenceRentalService.countAllRentalItemByStudentId(studentDto.getId());
                map.put("result", "success");
                map.put("studentInfo", studentInfo);
                map.put("inUseItemCount", inUseItemCount);
                map.put("allMyItemCount", allMyItemCount);
                // ResidenceRoomDto roomDto = residenceRentalService.getRoomDtoByStudentId(studentDto.getId());
                // map.put("roomDto", roomDto);
                // if(roomDto != null){
                //     map.put("roomDto", roomDto);
                // }else{
                //     map.put("roomDro", "roomDtoIsNull");
                // }
            }else{
                map.put("result", "notResiStudent");
            }
        }else{
            map.put("result", "notResiStudent");
        }

        return map;
    }

    @RequestMapping("renderBookmarkItemList")
    public List<Map<String, Object>> renderBookmarkItemList(HttpSession session){
        List<Map<String, Object>> list = new ArrayList<>();
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto != null){
            int studentId = studentDto.getId();
            ResidenceStudentDto residenceStudentDto = residenceRentalService.getResidenceStudentDtoByStId(studentDto.getId());
            if(residenceStudentDto != null){
                return residenceRentalService.getMyBookmarkItemByStIdLimit(studentId);
            }
        }
        return list;
    }
    
    @RequestMapping("renderAllBookMarkItemList")
    public List<Map<String, Object>> renderAllBookMarkItemList(HttpSession session){
        List<Map<String, Object>> list = new ArrayList<>();
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto != null){
            int studentId = studentDto.getId();
            ResidenceStudentDto residenceStudentDto = residenceRentalService.getResidenceStudentDtoByStId(studentDto.getId());
            if(residenceStudentDto != null){
                List<Map<String, Object>> mapLIst = residenceRentalService.getMyBookmarkItemByStId(studentId);
                return mapLIst;
            }else{
                Map<String, Object> map = new HashMap<>();
                map.put("result", false);
                map.put("message", "생활관에 거주 중인 학생이 아닙니다.");
                list.add(map);
            }
        }else{
            Map<String, Object> map = new HashMap<>();
            map.put("result", false);
            map.put("message", "로그인 필요");
            list.add(map);
        }
        return list;
    }

    @RequestMapping("resiStuRentalTable")
    public List<Map<String, Object>> resiStuRentalTable(HttpSession session){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto != null){
            int studentId = studentDto.getId();
            ResidenceStudentDto residenceStudentDto = residenceRentalService.getResidenceStudentDtoByStId(studentId);
            if(residenceStudentDto != null){
                List<Map<String, Object>> list = residenceRentalService.getStudentRentalTableByResiStudentId(residenceStudentDto.getId());
                return list;
            }else{
                return null;
            }
        }else{
            return null;
        }
    }

    // 반납 임박 항목
    @RequestMapping("quickReturnItem")
    public List<Map<String, Object>> quickReturnItem(HttpSession session){
        List<Map<String, Object>> data = new ArrayList<>();

        if(session!=null){
            StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
            if(studentDto != null){
                int studentId = studentDto.getId();
                List<Map<String, Object>> resultList = residenceRentalService.getHaveToQuickReturnItemByResiStuId(studentId);
                Map<String, Object> s = new HashMap<>();
                s.put("studentId", studentId);
                resultList.add(s);
                return resultList;
            } else {
            // 로그인 실패 메시지를 담은 Map 생성
            Map<String, Object> failMap = new HashMap<>();
            failMap.put("login", "fail");
            data.add(failMap); // 리스트에 추가
            }
        } else {
            // 세션 자체가 null인 경우도 처리
            Map<String, Object> failMap = new HashMap<>();
            failMap.put("login", "fail");
            data.add(failMap);
        }
        return data;
    }

    // 반납 신청
    @RequestMapping("returnRentalItem")
    public Map<String, Object> returnRentalItem(@RequestParam("applyId")int applyId){
        Map<String, Object> map = new HashMap<>();
        residenceRentalService.updateStatusToApplyReturnByApplyId(applyId);
        map.put("result", "success");
        return map;
    }
    // 반납 신청
    @RequestMapping("cancleRental")
    public Map<String, Object> cancleRental(HttpSession session, @RequestParam("applyId")int applyId){
        Map<String, Object> map = new HashMap<>();

        residenceRentalService.cancleRental(applyId);
        map.put("result", "success");
        return map;
    }

    // 분실 신고
    @RequestMapping("reportLostItem")
    public Map<String, Object> reportLostItem(@RequestParam("applyId")int applyId){
        Map<String, Object> map = new HashMap<>();
        residenceRentalService.reportLostItem(applyId);
        map.put("result", "success");
        return map;
    }
    
    // 남은 포인트 확인
    @RequestMapping("checkRemainingPoint")
    public Map<String, Object> checkRemainingPoint(HttpSession session, @RequestParam("itemId")int itemId){
        Map<String, Object> map = new HashMap<>();

        if(session != null){
            StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
            if(studentDto != null){
                int studentId = studentDto.getId();
                ResidenceStudentDto residenceStudentDto = residenceRentalService.getResidenceStudentDtoByStId(studentId);
                if(residenceStudentDto != null){
                    int residentStudentId = residenceStudentDto.getId();
                    Integer sumPoint = residenceRentalService.getPointSumByResiStuId(residentStudentId);
                    residenceRentalItemDTO itemDTO = residenceRentalService.getItemDtoByItemId(itemId);
                    if(sumPoint != null){
                        int requiredPoint = itemDTO.getRequiredPoint();
                        if(requiredPoint > sumPoint){
                            map.put("result", "cannotRental");
                        }else{
                            map.put("result", "rental");
                        }
                    }
                }else{
                    map.put("login", "resiMyPage");
                }
            }else{
                map.put("login", "resiMyPage");
            }

        }else{
            map.put("login", "resiMyPage"); // 아예 로그인 안한 사용자
        }
        return map;
    }
}

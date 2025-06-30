package com.choongang.univ.residence.rental.controller;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDTO;
import com.choongang.univ.residence.rental.dto.residenceRentalItemDetailedCategoryDTO;
import com.choongang.univ.residence.rental.service.RentalFileService;
import com.choongang.univ.residence.rental.service.residenceRentalService;

@Controller
@RequestMapping("residence/rental")
public class residenceRentalController {
    @Autowired 
    private residenceRentalService rentalService;
    @Autowired
    private RentalFileService fileService;

    @RequestMapping("adminAllItemPage")  // 전체 물품 목록 나오는 페이지
    public String adminRentalMainPage(Model model, HttpServletRequest request) {
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/adminAllItemPage";
    }
    @RequestMapping("adminCategoryItemPage")
    public String categoryItemListPage(Model model, HttpServletRequest request) {
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/adminCategoryItemPage";
    }
    @RequestMapping("studentRentalMainPage")
    public String studentRentalMainPage(){
        return "residence/rental/studentRentalMainPage";
    }
    @RequestMapping("adminRegisterItemPage")
    public String residenceRegisterRentalItemPage(Model model, HttpServletRequest request) {
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/adminRegisterItemPage";
    }

    @RequestMapping("saveItemProcess")
    public String saveItemProcess(
        @RequestParam("bigCategoryId") int bigCategoryId, // 대분류 id

        @RequestParam(value = "middleCategoryId", required = false) Integer middleCategoryId, // 중분류id (셀렉트)
        @RequestParam(value = "middleCategory", required = false) String middleCategory,  // 중분류 name (input) - 새로 저장

        @RequestParam("itemName") String itemName, // 개별물품명
        @RequestParam("description") String description, // 사용설명서
        @RequestParam("timeLimit") int timeLimit, // 이용 제한 시간
        @RequestParam("point") int point, // 대여 포인트
        @RequestParam("quantity") int quantity, // 등록 수량

        // 사진 파일들 업로드
        @RequestParam("uploadFiles") List<MultipartFile> uploadFiles

    ){
        residenceRentalItemDTO rentalItemDTO = new residenceRentalItemDTO();

        if(middleCategoryId == null){
            residenceRentalItemDetailedCategoryDTO rentalItemDetailedCategoryDTO = new residenceRentalItemDetailedCategoryDTO();
            rentalItemDetailedCategoryDTO.setCategoryId(bigCategoryId);
            rentalItemDetailedCategoryDTO.setName(middleCategory);

            rentalService.saveMiddleCategory(rentalItemDetailedCategoryDTO);

            rentalItemDTO.setDetailedCategoryId(rentalItemDetailedCategoryDTO.getId()); // useGeneratedKeys="true" keyProperty="id" 해서 바로 사용 가능!
        }else{
            rentalItemDTO.setDetailedCategoryId(middleCategoryId);
        }

        rentalItemDTO.setUserGuide(description);
        rentalItemDTO.setUsageLimitHours(timeLimit);
        rentalItemDTO.setRequiredPoint(point);
        rentalItemDTO.setName(itemName);
        // 물품 저장
        List<Integer> savedItemIds = new ArrayList<>();
        for (int i = 0; i < quantity; i++) {
            residenceRentalItemDTO item = new residenceRentalItemDTO();
            item.setDetailedCategoryId(rentalItemDTO.getDetailedCategoryId());
            item.setUserGuide(rentalItemDTO.getUserGuide());
            item.setUsageLimitHours(rentalItemDTO.getUsageLimitHours());
            item.setRequiredPoint(rentalItemDTO.getRequiredPoint());
            item.setName(rentalItemDTO.getName());

            rentalService.registerRentalItem(item);
            savedItemIds.add(item.getId());
        }

        try {
            if (uploadFiles != null) {
                 Integer firstItemId = savedItemIds.get(0); // 첫 번째로 저장된 item ID에만 저장
                for (MultipartFile multipartFile : uploadFiles) {
                    if (!multipartFile.isEmpty()) {
                        fileService.saveImage(multipartFile, firstItemId);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/residence/rental/adminAllItemPage";
    }

    @RequestMapping("adminApproveRequestPage")
    public String adminApproveRequestPage(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/adminApproveRequestPage";
    }
    @RequestMapping("adminRentalStatus")
    public String adminRentalStatus(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/adminRentalStatus";
    }
    @RequestMapping("adminItemIssuesPage")
    public String adminItemIssuesPage(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/adminItemIssuesPage";
    }

    @RequestMapping("adminRentalPointStatus")
    public String adminRentalPointStatus(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/rental/adminRentalPointStatus";
    }
    @RequestMapping("adminRentalStatistics")
    public String adminRentalStatistics(Model model, HttpServletRequest request){
        model.addAttribute("currentUri", request.getRequestURI());

        int totalItems = rentalService.getAllItemCount();
        model.addAttribute("totalItems", totalItems);
        int rentalItems = rentalService.getRentalItemCount();
        model.addAttribute("rentalItems", rentalItems);
        int getAllRentalCount = rentalService.getAllRentalCount();
        model.addAttribute("allRentalCount", getAllRentalCount);

        int getOverdueItemsCount = rentalService.getOverdueItemsCount();
        model.addAttribute("overdueItemsCount", getOverdueItemsCount);
        

        return "residence/rental/adminRentalStatistics";
    }
}

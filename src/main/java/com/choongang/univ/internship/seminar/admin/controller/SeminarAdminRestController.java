package com.choongang.univ.internship.seminar.admin.controller;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.choongang.univ.barrierfree.linku.controller.AdminController;
import com.choongang.univ.internship.seminar.admin.service.SeminarAdminServiceImpl;
import com.choongang.univ.internship.seminar.admin.service.SeminarRoomImageServiceImpl;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomImgDto;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/admin/seminar")
public class SeminarAdminRestController {

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;


    private final SeminarRoomImageServiceImpl seminarRoomImageServiceImpl;

    @Autowired
    private SeminarAdminServiceImpl seminarAdminServiceImpl;

    SeminarAdminRestController(SeminarRoomImageServiceImpl seminarRoomImageServiceImpl, AdminController adminController) {
        this.seminarRoomImageServiceImpl = seminarRoomImageServiceImpl;
    }
    @GetMapping("/approvalList")
    public Map<String, Object> getApprovalList(
            @RequestParam(value="page", defaultValue = "1") int page,
            @RequestParam(value="size",defaultValue = "10") int size,
            @RequestParam(value="statusList",required = false) List<String> statusList,
            @RequestParam(value="field",required = false) String field,
            @RequestParam(value="keyword",required = false) String keyword,
            HttpSession session) {

        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (admin == null) return Map.of("content", List.of(), "currentPage", 1, "totalPages", 1);

        int offset = (page - 1) * size;
        List<InternshipSeminarDto> content = seminarAdminServiceImpl.findSeminarByStatusListPaged(statusList, field, keyword, offset, size);
        int totalCount = seminarAdminServiceImpl.countSeminarByStatusList(statusList, field, keyword);

        int totalPages = (int) Math.ceil((double) totalCount / size);

        return Map.of(
                "content", content,
                "currentPage", page,
                "totalPages", totalPages
        );
    }

    @GetMapping("/approvedList")
    public Map<String, Object> getApprovedList(
            @RequestParam(value="page", defaultValue = "1") int page,
            @RequestParam(value="size",defaultValue = "10") int size,
            @RequestParam(value="statusList",required = false) List<String> statusList,
            @RequestParam(value="field",required = false) String field,
            @RequestParam(value="keyword",required = false) String keyword,
            HttpSession session) {

        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (admin == null) return Map.of("content", List.of(), "currentPage", 1, "totalPages", 1);

        int offset = (page - 1) * size;
        List<InternshipSeminarDto> content = seminarAdminServiceImpl.findSeminarByStatusListPaged(statusList, field, keyword, offset, size);
        int totalCount = seminarAdminServiceImpl.countSeminarByStatusList(statusList, field, keyword);

        int totalPages = (int) Math.ceil((double) totalCount / size);

        return Map.of(
                "content", content,
                "currentPage", page,
                "totalPages", totalPages
        );
    }

    //상태 업데이트 처리
    @PostMapping("/updateSeminarStatus")
    public Map<String,Object> updateSeminarStatus(HttpSession session, @RequestBody Map<String,String> request){
        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");
        Map<String,Object> map = new HashMap<>();
        if(admin == null){
            map.put("result","fail");
            return map;
        }
        int id = Integer.parseInt(request.get("id"));
        String status = request.get("status");
        map.put("result", "success");
        System.out.println(status + "," + id);
        seminarAdminServiceImpl.updateSeminarStatus(status, id);
        return map;
    }
    // 세미나실 목록
    @GetMapping("/getSeminarRoomList")
    public List<Map<String,Object>> getSeminarRoomList(){
        List<Map<String,Object>> mapList = new ArrayList<>();
        List<InternshipSeminarRoomDto> roomList = seminarRoomImageServiceImpl.getAllSeminarRooms();
        for(InternshipSeminarRoomDto room : roomList){
            Map<String,Object> map = new HashMap<>();
            map.put("room", room);
            List<InternshipSeminarRoomImgDto> roomImgList = seminarRoomImageServiceImpl.getImagesBySeminarRoomId(room.getId());
            map.put("images", roomImgList);
            mapList.add(map);
        }

        return mapList;
    }
    @GetMapping("/getSeminarRoomDeatil")
    public Map<String,Object> getSeminarRoomList(@RequestParam("roomId")int roomId){
        Map<String,Object> map = new HashMap<>();
        List<InternshipSeminarRoomDto> roomList = seminarRoomImageServiceImpl.getSeminarRoomById(roomId);
        List<InternshipSeminarRoomImgDto> roomImgList = seminarRoomImageServiceImpl.getImagesBySeminarRoomId(roomId);
        map.put("images", roomImgList);
        map.put("room", roomList);

        return map;
    }
    @PostMapping("/addSeminarRoom")
    public Map<String, Object> addSeminarRoom(
        @RequestPart("data") InternshipSeminarRoomDto dto,
        @RequestPart("files") List<MultipartFile> files,
        HttpSession session
    ) {
        Map<String, Object> map = new HashMap<>();

        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (admin == null) {
            map.put("result", "fail");
            return map;
        }

        dto.setAdminId(admin.getId());

        try {
            // 1. 세미나실 등록 (이미지는 null로 등록)
            int seminarRoomId = seminarRoomImageServiceImpl.saveRoom(dto);
            System.out.println("seminarRoomId: " + seminarRoomId);

            String firstImagePath = null;

            // 2. 파일 저장
            if (files != null) {
                for (int i = 0; i < files.size(); i++) {
                    MultipartFile file = files.get(i);
                    if (file.isEmpty()) continue;

                    // 저장 경로: fileRootPath/seminarRoom
                    String saveDir = fileRootPath + "seminarRoom/";
                    File dir = new File(saveDir);
                    if (!dir.exists()) dir.mkdirs();

                    String originalName = file.getOriginalFilename();
                    String newFileName = UUID.randomUUID() + "_" + originalName;
                    String fullPath = saveDir + "/" + newFileName;

                    // 실제 저장
                    file.transferTo(new File(fullPath));

                    // 웹에서 접근할 상대경로
                    String relativePath = "/uploadFiles/seminarRoom/" + newFileName;

                    // DB에 이미지 저장
                    seminarRoomImageServiceImpl.saveImage(seminarRoomId, relativePath);
                    if (i == 0) {
                        firstImagePath = relativePath;
                        dto.setRoomImg(firstImagePath);
                        seminarRoomImageServiceImpl.updateRoomImage(seminarRoomId, firstImagePath);
                    }
                }
            }

            map.put("result", "success");
        } catch (Exception e) {
            e.printStackTrace();
            map.put("result", "fail");
        }

        return map;
    }   

    @GetMapping("attendedManagerList")
    public Map<String,Object> attendedManagerList(@RequestParam(value = "seminarId",required = false)Integer seminarId){
        Map<String,Object> map = new HashMap<>();
        List<Map<String,Object>> list = seminarAdminServiceImpl.attendedManagerList(seminarId);
        map.put("attendList", list);
        return map;
    }

    @PostMapping("attendance")
    public Map<String,Object> updateStatus(@RequestBody Map<String,Object> request){
        Map<String,Object> response = new HashMap<>();
        System.out.println(request);
        try {
            int seminarId = (int) request.get("seminarId");
            List<Map<String, Object>> attendances = (List<Map<String, Object>>) request.get("attendances");

            seminarAdminServiceImpl.updateStudentStatus(seminarId, attendances);
            response.put("result", "success");
        } catch (Exception e) {
            e.printStackTrace();
            response.put("result", "fail");
        }
        return response;
    }
    @GetMapping("attendSeminarList")
    public Map<String,Object> attendSeminarList(){
        Map<String,Object> map = new HashMap<>();
        List<InternshipSeminarDto> list = seminarAdminServiceImpl.findSeminarLists();
        map.put("seminarLists", list);
        return map;
    }
    @GetMapping("searchoffSetSeminar")
    public Map<String,Object> searchoffSetSeminar(@RequestParam("keyWord")String keyWord){
        List<InternshipSeminarDto> list =  seminarAdminServiceImpl.searchoffSetSeminar(keyWord);
        Map<String,Object> map = new HashMap<>();
        map.put("offSetList", list);
        return map;
    }

    @GetMapping("updateApprovalList")
    public Map<String,Object> updateApprovalList(){
        List<Map<String,Object>> list = seminarAdminServiceImpl.updateApprovalList();
        Map<String,Object> map = new HashMap<>();
        map.put("getUpdateApprovalList",list);
        return map;

    }
    @GetMapping("deleteApprovalList")
    public Map<String,Object> deleteApprovalList(){
        List<Map<String,Object>> list = seminarAdminServiceImpl.deleteApprovalList();
        Map<String,Object> map = new HashMap<>();
        map.put("getDeleteApprovalList", list);
        return map;
    }
    @GetMapping("/getSeminarComparison")
    public Map<String,Object> getSeminarComparison(@RequestParam("tempId")int tempId){
        return seminarAdminServiceImpl.selectSeminarComparison(tempId);
    }
    @PostMapping("/approveUpdate")
    public Map<String, Object> approveUpdate(@RequestParam("tempId")int tempId) {
        Map<String, Object> map = new HashMap<>();
        try {
            seminarAdminServiceImpl.approveUpdate(tempId);
            map.put("result", "success");
        } catch (Exception e) {
            map.put("result", "fail");
            map.put("message", e.getMessage());
            e.printStackTrace();
        }
        return map;
    }
    @PostMapping("/approveDelete")
    public Map<String, Object> approveDelete(@RequestParam("tempId")int tempId, @RequestParam("rejectReason")String rejectReason) {
        Map<String, Object> map = new HashMap<>();
        try {
            seminarAdminServiceImpl.updateStatusChange(tempId, rejectReason);
            map.put("result", "success");
        } catch (Exception e) {
            map.put("result", "fail");
            map.put("message", e.getMessage());
            e.printStackTrace();
        }
        return map;
    }
    @PostMapping("/approveDeleteConfirm")
    public Map<String, Object> approveDeleteConfirm(@RequestParam("seminarId") int seminarId) {
        Map<String, Object> map = new HashMap<>();
        try {
            seminarAdminServiceImpl.approveDeleteSeminar(seminarId); // 실제로 상태를 '삭제'로 변경하는 로직
            map.put("result", "success");
        } catch (Exception e) {
            map.put("result", "fail");
            map.put("message", e.getMessage());
            e.printStackTrace();
        }
        return map;
    }
    @GetMapping("updateSeminarStatusCancel")
    public Map<String,Object> updateSeminarStatusCancel(@RequestParam("seminarId")int seminarId, @RequestParam("rejectReason")String rejectReason){
        Map<String,Object> map = new HashMap<>();
        try{
            seminarAdminServiceImpl.updateSeminarStatusCancel(seminarId, rejectReason); //삭제 반려 상태 변경
            map.put("result","success");
        } catch(Exception e){
            map.put("result","fail");
            e.printStackTrace();
        }
        return map;
    }

    
}

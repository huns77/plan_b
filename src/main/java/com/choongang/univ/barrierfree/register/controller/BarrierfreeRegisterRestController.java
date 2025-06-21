package com.choongang.univ.barrierfree.register.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;



import com.choongang.univ.barrierfree.register.dto.BfRegisterHelperMatchingDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterHelperStatusDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterMatchingAfterDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterMatchingCancelDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterMatchingInfoDto;
import com.choongang.univ.barrierfree.register.service.BarrierfreeRegisterServiceImpl;
import com.choongang.univ.portal.dto.SemesterDto;



@RestController
@RequestMapping("api/barrierFree/register")
public class BarrierfreeRegisterRestController {

    @Autowired
    private BarrierfreeRegisterServiceImpl barrierfreeRegisterService;



    @RequestMapping("dsInfoModal")
    public List<Map<String, Object>> dsInfoModal(@RequestParam("dsId") int dsId){
        return barrierfreeRegisterService.forDsInfo(dsId);
    }

    @RequestMapping("matchingInfoModal")
    public List<Map<String, Object>> matchingInfoModal(@RequestParam("id") int id){
        return barrierfreeRegisterService.forMatchingInfo(id);
    }

    @RequestMapping("cancelInfoModal")
    public Map<String, Object> cancelInfoModal(@RequestParam("matchingId") int matchingId){
        return barrierfreeRegisterService.forCancel(matchingId);
    }

    @RequestMapping("presentInfoModal")
    public Map<String, Object> presentInfoModal(@RequestParam("matchingId") int matchingId, @RequestParam("weekId") int weekId){
        return barrierfreeRegisterService.forCheckInfo(matchingId, weekId);
    }

    @RequestMapping("afterInfoModal")
    public Map<String, Object> afterInfoModal(@RequestParam("matchingId") int matchingId){
        return barrierfreeRegisterService.forAfter(matchingId);
    }

    @RequestMapping("afterProcess")
    public void afterProcess(@RequestBody BfRegisterMatchingAfterDto afterDto){
        barrierfreeRegisterService.matchingAfter(afterDto);
    }


    @RequestMapping("deleteDsProcess")
    public void deleteDsProcess(@RequestParam("id") int id){
       barrierfreeRegisterService.deleteDs(id);
    }

    @RequestMapping("cancelProcess")
    public void cancelProcess(@RequestParam("id") int id,
    @RequestBody BfRegisterMatchingCancelDto cancelDto){
        barrierfreeRegisterService.updateMatchingCancel(id);

        int helperId = barrierfreeRegisterService.getMatchingInfoById(id).getHelperId();
        barrierfreeRegisterService.updateHelperStop(helperId);

        cancelDto.setMatchingId(id);
        barrierfreeRegisterService.matchingCancelRegister(cancelDto);
    }

    @RequestMapping("presentProcess")
    public void presentProcess(@RequestBody BfRegisterHelperStatusDto dto){
        barrierfreeRegisterService.presentRegister(dto.getMatchingId(), dto.getWeekId());

        // 2) 만약 '이상 있음' 이면 상세 내용 포함 업데이트
        if ("이상 있음".equals(dto.getPresent())) {
            barrierfreeRegisterService.updateHelperPresent(dto);
        }
    }

    @RequestMapping("allDsList")
    public List<Map<String, Object>> allDsList(){
        return barrierfreeRegisterService.getAllDisabilityStudents();
    }

    @RequestMapping("pagedDsList")
    public Map<String, Object> pagedDsList(@RequestParam("page") int page, @RequestParam("size") int size, @RequestParam(value = "keyword", required = false) String keyword) {
         return barrierfreeRegisterService.getPagedDisabilityStudents(page, size, keyword);
    }

    @RequestMapping("pagedDsMatching")
    public Map<String, Object> pagedDsMatching(@RequestParam("page") int page, @RequestParam("size") int size) {
        return barrierfreeRegisterService.getPagedDsMathing(page, size);
    }

    @RequestMapping("pagedHelperMatching")
    public Map<String, Object> pagedHelperMatching (@RequestParam("page") int page, @RequestParam("size") int size) {
        return barrierfreeRegisterService.getPagedHelperMatching(page, size);
    }

    @RequestMapping("pagedNowMatching")
    public Map<String, Object> pagedNowMatching (@RequestParam("page") int page, @RequestParam("size") int size) {
        return barrierfreeRegisterService.getPagedNowMatching(page, size);
    }
    
    @RequestMapping("pagedMatchingCancel")
    public Map<String, Object> pagedMatchingCancel (@RequestParam("page") int page, @RequestParam("size") int size) {
        return barrierfreeRegisterService.getPagedMatchingCancel(page, size);
    }

    @RequestMapping("pagedNowHelper")
    public Map<String, Object> pagedNowHelper (@RequestParam("page") int page, @RequestParam("size") int size) {
        return barrierfreeRegisterService.getPagedNowHelper(page, size);
    }

    @RequestMapping("pagedBlack")
    public Map<String, Object> pagedBlack (@RequestParam("page") int page, @RequestParam("size") int size) {
        return barrierfreeRegisterService.getPagedBlckList(page, size);
    }

    @RequestMapping("helperMatchingProcess")
    public Map<String, Object> helperMatchingProcess(
    @RequestBody BfRegisterHelperMatchingDto helperMatchingDto) {
        System.out.println("helperMatchingDto = " + helperMatchingDto);  

        SemesterDto nextSemester = barrierfreeRegisterService.getNextSemester();
        helperMatchingDto.setSemesterId(nextSemester.getId());

        barrierfreeRegisterService.HelperMatchingRegister(helperMatchingDto);
        System.out.println("생성된 매칭 ID: " + helperMatchingDto.getId());
        barrierfreeRegisterService.updateHelperStatus(helperMatchingDto.getHelperId());

        List<BfRegisterMatchingInfoDto> matchingInfo = helperMatchingDto.getMatchingInfo();
        if (matchingInfo != null) {
            for (BfRegisterMatchingInfoDto infoDto : matchingInfo){
                System.out.println("매칭 정보 - dayOfWeek: " + infoDto.getDayOfWeek()
                + ", startTime: " + infoDto.getStartTime()
                + ", endTime: " + infoDto.getEndTime());
                infoDto.setMatchingId(helperMatchingDto.getId());
                barrierfreeRegisterService.MatchingInfoRegister(infoDto);
            }
        }

        barrierfreeRegisterService.updateCurrentStatus(helperMatchingDto.getDsRequestId());

        Map<String, Object> map = new HashMap<>();
        map.put("result", "success");
        return map;
    }





}

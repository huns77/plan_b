package com.choongang.univ.barrierfree.register.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterHelperMatchingDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterMatchingCancelDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterMatchingInfoDto;
import com.choongang.univ.barrierfree.register.service.BarrierfreeRegisterServiceImpl;
import com.choongang.univ.portal.dto.SemesterDto;

import jakarta.servlet.http.HttpSession;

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

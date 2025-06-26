package com.choongang.univ.residence.community.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.residence.community.dto.ResidenceCommunityUserDto;
import com.choongang.univ.residence.community.service.ResidenceCommunityService;

@RestController
@RequestMapping("rest/residence/community")
public class RestResidenceCommunityController {

    @Autowired
    private ResidenceCommunityService residenceCommunityService;

    @RequestMapping("registerResidenceCommunityUserProcess")
    public Map<String, Object> registerResidenceCommunityUserProcess(
    @RequestParam("residenceStudentId") int residenceStudentId,
    @RequestParam("nickname") String nickname,
    @RequestParam(value = "profileImage", required = false) String profileImage,
    @RequestParam("profileIntroduction") String profileIntroduction) {

        System.out.println("processIsGoing");
        System.out.println("processIsGoing");

        ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();

        residenceCommunityUserDto.setResidenceStudentId(residenceStudentId);
        residenceCommunityUserDto.setNickname(nickname);
        residenceCommunityUserDto.setProfileImage(profileImage);
        residenceCommunityUserDto.setProfileIntroduction(profileIntroduction);

        residenceCommunityService.registerResidenceCommunityUserAndInsertUserInformation(residenceCommunityUserDto);
        residenceCommunityService.activateResidenceCommunityMemberCondition(residenceStudentId);

        Map<String, Object> map = new HashMap<>();

        map.put("result", "successed");

        return map;

    }

    @RequestMapping("editMyProfileProcess")
    public Map<String, Object> editMyProfileProcess(
    @RequestParam("residenceStudentId") int residenceStudentId,
    @RequestParam("nickname") String nickname,
    @RequestParam("profileIntroduction") String profileIntroduction) {

        Map<String, Object> map = new HashMap<>();

        ResidenceCommunityUserDto residenceCommunityUserDto = new ResidenceCommunityUserDto();

        residenceCommunityUserDto.setResidenceStudentId(residenceStudentId);
        residenceCommunityUserDto.setNickname(nickname);
        residenceCommunityUserDto.setProfileIntroduction(profileIntroduction);

        residenceCommunityService.editUserInformationByUserId(residenceCommunityUserDto);

        map.put("result", "successed");

        return map;

    }

    @RequestMapping("articleLikeChecked")
    public Map<String, Object> ArticleLikeChecked() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 내가 좋아요를 했는지

    //

    @RequestMapping("articleLikeUnchecked")
    public Map<String, Object> ArticleLikeUnchecked() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 내가 좋아요를 하지 않았는지

    //

    @RequestMapping("totalLikeCountOnArticle")
    public Map<String, Object> totalLikeCountOnArticle() {
    
        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 게시물의 좋아요 개수 구하기

    //

    @RequestMapping("storeArticle")
    public Map<String, Object> storeArticle() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 새로고침 없이 내 보관함에 게시물 저장하기

    //


    @RequestMapping("writeComment")
    public Map<String, Object> writeComment() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 새로고침 없이 댓글 쓰기

    //

    @RequestMapping("updateComment")
    public Map<String, Object> updateComment() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 새로고침 없이 댓글 수정

    //

    @RequestMapping("deleteComment")
    public Map<String, Object> deleteComment() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 새로고침 없이 댓글 삭제

    //

    @RequestMapping("totalCommentCountOnArticle")
    public Map<String, Object> totalCommentCountOnArticle() {

        Map<String, Object> map = new HashMap<>();

        return map;

    }

    // [ explanations ]

    // 댓글 개수 구하기

    //

    @RequestMapping("withdrawMyResidenceCommunityUserStatusProcess")
    public Map<String, Object> withdrawMyResidenceCommunityUserStatusProcess(
    @RequestParam("residenceStudentId") int residenceStudentId) {

        Map<String, Object> map = new HashMap<>();

        residenceCommunityService.deleteMyResidenceCommunityUserInformation(residenceStudentId);
        residenceCommunityService.deactivateResidenceCommunityMemberCondition(residenceStudentId);

        map.put("result", "succeessed");

        return map;

    }


}

// [ explanations ]

// RestController 로, 사이트 새로고침 없이 해당 구문을 실행할 수 있도록 함.

//
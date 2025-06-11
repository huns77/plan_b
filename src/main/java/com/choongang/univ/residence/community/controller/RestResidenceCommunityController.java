package com.choongang.univ.residence.community.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rest/residence/community")
public class RestResidenceCommunityController {

    @RequestMapping("ArticleLikeChecked")
    public void ArticleLikeChecked() {}

    // [ explanations ]

    //

    @RequestMapping("ArticleLikeUnchecked")
    public void ArticleLikeUnchecked() {}

    // [ explanations ]

    //

    @RequestMapping("writeComment")
    public void writeComment() {}

    // [ explanations ]

    // 새로고침 없이 댓글 쓰기

    //

    @RequestMapping("updateComment")
    public void updateComment() {}

    // [ explanations ]

    // 새로고침 없이 댓글 수정

    //

    @RequestMapping("deleteComment")
    public void deleteComment() {}

    // [ explanations ]

    // 새로고침 없이 댓글 삭제

    //

}

// [ explanations ]

// RestController 로, 사이트 새로고침 없이 해당 구문을 실행할 수 있도록 함.

//

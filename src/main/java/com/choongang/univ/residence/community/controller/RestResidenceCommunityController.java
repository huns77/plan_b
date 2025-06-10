package com.choongang.univ.residence.community.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rest/residence/community")
public class RestResidenceCommunityController {

    @RequestMapping("ArticleLikeChecked")
    public void ArticleLikeChecked() {}

    @RequestMapping("ArticleLikeUnchecked")
    public void ArticleLikeUnchecked() {}

    @RequestMapping("writeComment")
    public void writeComment() {}

    @RequestMapping("updateComment")
    public void updateComment() {}

    @RequestMapping("deleteComment")
    public void deleteComment() {}

}

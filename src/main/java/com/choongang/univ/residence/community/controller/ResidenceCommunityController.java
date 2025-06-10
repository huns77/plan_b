package com.choongang.univ.residence.community.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("residence")
public class ResidenceCommunityController {

    @RequestMapping("communityPage")
    public String communityPage() {

        return "residence/community/communityPage";

    }

    @RequestMapping("boardPage")
    public String boardPage() {

        return "residence/community/boardPage";

    }

    @RequestMapping("writeArticlePage")
    public String writeArticlePage() {

        return "residence/community/writeArticlePage";

    }

    @RequestMapping("userActivitiesPage")
    public String userActivitiesPage() {

        return "residence/community/userActivitiesPage";

    }

    @RequestMapping("readArticlePage")
    public String readArticlePage() {

        return "residence/community/readArticlePage";

    }

}

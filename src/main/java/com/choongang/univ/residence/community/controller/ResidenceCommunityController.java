package com.choongang.univ.residence.community.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("residence/community")
public class ResidenceCommunityController {

    @RequestMapping("mainPage")
    public String mainPage() {

        return "residence/community/residenceCommunityMainPage";

    }

    @RequestMapping("boardPage")
    public String boardPage() {

        return "residence/community/residenceCommunityBoardPage";

    }

    @RequestMapping("writeArticlePage")
    public String writeArticlePage() {

        return "residence/community/residenceCommunityWriteArticlePage";

    }

    @RequestMapping("userActivitiesPage")
    public String userActivitiesPage() {

        return "residence/community/residenceCommunityUserActivitiesPage";

    }

    @RequestMapping("readArticlePage")
    public String readArticlePage() {

        return "residence/community/residenceCommunityReadArticlePage";

    }

}

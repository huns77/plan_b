package com.choongang.univ.portal.home;


import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequestMapping("portal")
@RequiredArgsConstructor
public class PortalHomeController {

    @RequestMapping("mainPage")
    public String mainPage() {
        return "/portal/home/studentPortal";
    }

    @GetMapping("kakao/studentKakaoLogout")
    public String afterKakaoLogout(HttpSession session) {
        session.invalidate(); // 여기서 세션 무효화!
        return "redirect:/portal/mainPage";
    }
}

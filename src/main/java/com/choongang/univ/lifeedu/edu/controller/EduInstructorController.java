package com.choongang.univ.lifeedu.edu.controller;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.service.LeEduInstructorServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("exRelation/lifeEduStudent/instructor")
public class EduInstructorController {

    @Autowired
    private LeEduInstructorServiceImpl leEduInstructorServiceImpl;

    // 공통 분반 정보 세팅 메서드
    private void setCommonModelAttributes(int sectionId, Model model) {
        LeLectureSectionDto sectionDto = leEduInstructorServiceImpl.getLectureSectionById(sectionId);
        model.addAttribute("section", sectionDto);

        List<LeLectureTimeDto> timeList = leEduInstructorServiceImpl.getLectureTimeListBySectionId(sectionId);
        model.addAttribute("timeList", timeList);

        LeLectureDto lectureDto = leEduInstructorServiceImpl.getLectureById(sectionDto.getLectureId());
        model.addAttribute("lecture", lectureDto);

        model.addAttribute("studentCount", leEduInstructorServiceImpl.getStudentCountBySectionId(sectionId));
    }

    @ModelAttribute
    public void addAdminInfoToModel(Model model, HttpSession session) {
        LeLecturerDto lecturer = (LeLecturerDto)session.getAttribute("leLecturerLoginInfo");
        if (lecturer != null) {
            model.addAttribute("lecturerName", lecturer.getName());
        }
    }

    @RequestMapping("myLecturePage")
    public String myLecturePage(HttpSession session, Model model) {
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");
        if (exRelationDto == null) {
            return "redirect:/portal/exRelationLoginPage";
        }
        LeLecturerDto leLecturerDto = leEduInstructorServiceImpl.getLecturerByExRelationId(exRelationDto.getId());
        if (leLecturerDto == null) {
            log.warn("세션에 로그인된 강사 정보가 없습니다.");
            return "redirect:/portal/exRelationLoginPage";
        }
        model.addAttribute("lecturerId", leLecturerDto.getId());
        return "lifeedu/edu/instructor/myLecturePage";
    }

    @GetMapping("/sectionDetail")
    public String getSectionDetail(@RequestParam("sectionId") int sectionId, Model model) {
        setCommonModelAttributes(sectionId, model);
        return "lifeedu/edu/instructor/notice";
    }

    record SessionWithDate(int index, LocalDate date) {}

    private DayOfWeek convertToDayOfWeek(String dayKor) {
        return switch (dayKor) {
            case "MON" -> DayOfWeek.MONDAY;
            case "TUE" -> DayOfWeek.TUESDAY;
            case "WED" -> DayOfWeek.WEDNESDAY;
            case "THU" -> DayOfWeek.THURSDAY;
            case "FRI" -> DayOfWeek.FRIDAY;
            case "SAT" -> DayOfWeek.SATURDAY;
            case "SUN" -> DayOfWeek.SUNDAY;
            default -> DayOfWeek.MONDAY;
        };
    }

    @RequestMapping("attendence")
    public String attendence(@RequestParam("sectionId") int sectionId, Model model) {
        setCommonModelAttributes(sectionId, model);
        List<LeStudentDto> studentList = leEduInstructorServiceImpl.getStudentListBySectionId(sectionId);
        model.addAttribute("studentList", studentList);

        LeLectureSectionDto section = leEduInstructorServiceImpl.getLectureSectionById(sectionId);
        List<LeLectureTimeDto> timeList = leEduInstructorServiceImpl.getLectureTimeListBySectionId(sectionId);

        LocalDate startDate = section.getStartDate();

        List<Integer> sortedIndexList = IntStream.iterate(0, i -> i + 1)
            .mapToObj(i -> {
                int weekNum = i / timeList.size();
                int timeIndex = i % timeList.size();
                LeLectureTimeDto t = timeList.get(timeIndex);

                DayOfWeek targetDay = convertToDayOfWeek(t.getDayOfWeek());
                LocalDate baseDate = startDate.plusWeeks(weekNum);
                int offset = targetDay.getValue() - baseDate.getDayOfWeek().getValue();
                LocalDate actualDate = baseDate.plusDays(offset);

                return new SessionWithDate(i, actualDate);
            })
            .filter(s -> !s.date.isBefore(startDate))
            .limit(section.getTotalSession())
            .sorted(Comparator.comparing(s -> s.date))
            .map(s -> s.index)
            .collect(Collectors.toList());

        model.addAttribute("sortedIndexList", sortedIndexList);

        return "lifeedu/edu/instructor/attendence";
    }

    @RequestMapping("testPage")
    public String testPage(@RequestParam("sectionId") int sectionId, Model model) {
        setCommonModelAttributes(sectionId, model);
        return "lifeedu/edu/instructor/testPage";
    }

    @RequestMapping("registerAssignmentPage")
    public String registerAssignmentPage(@RequestParam("sectionId") int sectionId, Model model) {
        setCommonModelAttributes(sectionId, model);
        return "lifeedu/edu/instructor/registerAssignmentPage";
    }

    @RequestMapping("registerScore")
    public String registerScore(@RequestParam("sectionId") int sectionId, Model model) {
        setCommonModelAttributes(sectionId, model);
        return "lifeedu/edu/instructor/registerScore";
    }

    @RequestMapping("gradeAssignment")
    public String gradeAssignment(
        @RequestParam("sectionId") int sectionId,
        @RequestParam("assignmentId") int assignmentId,
        Model model
    ) {
        model.addAttribute("assignment", leEduInstructorServiceImpl.getAssignmentById(assignmentId));
        setCommonModelAttributes(sectionId, model);
        return "lifeedu/edu/instructor/gradeAssignment";
    }

    @GetMapping("survey")
    public String lectureEvaluationPage(@RequestParam("sectionId") int sectionId, Model model) {
        int lectureId = leEduInstructorServiceImpl.getLectureBySectionId(sectionId).getId();
        List<LeLectureEvaluationQuestionDto> questionList = leEduInstructorServiceImpl.getLectureEvaluationByLectureId(lectureId);
        model.addAttribute("questionList", questionList);
        setCommonModelAttributes(sectionId, model);
        return "lifeedu/edu/instructor/survey";
    }

    @RequestMapping("oldLecturePage")
    public String oldLecturePage(HttpSession session, Model model) {
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");
        if (exRelationDto == null) {
            return "redirect:/portal/exRelationLoginPage";
        }
        LeLecturerDto leLecturerDto = leEduInstructorServiceImpl.getLecturerByExRelationId(exRelationDto.getId());
        model.addAttribute("lecturerId", leLecturerDto.getId());
        return "lifeedu/edu/instructor/oldLecturePage";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/portal/exRelationLoginPage";
    }
}

package com.choongang.univ.job.idea.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import javax.management.RuntimeErrorException;

import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties.Admin;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.job.idea.dto.AdminNoticeDto;
import com.choongang.univ.job.idea.dto.CategoryItemDto;
import com.choongang.univ.job.idea.dto.IdeaCommentDto;
import com.choongang.univ.job.idea.dto.IdeaDto;
import com.choongang.univ.job.idea.dto.IdeaParticipationDto;
import com.choongang.univ.job.idea.dto.LikeDto;
import com.choongang.univ.job.idea.dto.MyIdeaDto;
import com.choongang.univ.job.idea.dto.MyIdeaSummaryDto;

import com.choongang.univ.job.idea.dto.MyParticipationIdeaDto;
import com.choongang.univ.job.idea.mapper.IdeaCategoryMapper;
import com.choongang.univ.job.idea.mapper.IdeaMapper;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;
import net.coobird.thumbnailator.Thumbnails;

@Service
public class IdeaServiceImpl {
    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    @Autowired
    private IdeaMapper ideaMapper;

    @Autowired
    private IdeaCategoryMapper ideaCategoryMapper;

    // 아이디어 등록 기능
    // 컨트롤러에서 IdeaDto를 받아와서 DB에 insert하는 역할
    @RequestMapping("itemInsertPage")
    public int insertIdea(IdeaDto ideaDto) {
        // 아이디어 등록 시 세션에서 studentId를 가져와서 설정하는 로직이 필요할 수 있음
        return ideaMapper.insertIdea(ideaDto);
    }
    public List<IdeaDto> selectIdeaList() {
        return ideaMapper.selectIdeaList();
    }


    public IdeaDto selectIdeaById(int ideaId) {
            ideaMapper.incrementViewCount(ideaId); // 조회수 1 증가
        return ideaMapper.selectIdeaWithStudentById(ideaId); // 아이디어 + 학생 정보 조회
    }
    
    public void insertIdeaComment(IdeaCommentDto ideaCommentDto) {
        ideaMapper.insertIdeaComment(ideaCommentDto);
    }
    public List<IdeaCommentDto> selectCommentListByIdeaId(int ideaId) {
        return ideaMapper.selectCommentListByIdeaId(ideaId);
    }

    // 댓글 수정 기능
    public void updateIdeaComment(IdeaCommentDto ideaCommentDto, int sessionStudentId){
        // 1. commentId로 기존 댓글 하나 가져오기
        IdeaCommentDto origin = ideaMapper.selectIdeaCommentById(ideaCommentDto.getCommentId());
        if(origin.getStudentId()== sessionStudentId) {
            ideaMapper.updateIdeaComment(ideaCommentDto);
        }else {
            throw new RuntimeException("댓글 수정 권한이 없습니다.");
        }
    }

        public void deleteIdeaComment(IdeaCommentDto ideaCommentDto, int sessionStudentId){
            // 1. 기존 댓글 1개 조회
            IdeaCommentDto origin = ideaMapper.selectIdeaCommentById(ideaCommentDto.getCommentId());
            // 2. 로그인한 사용자가 작성자인 경우에만 삭제
            if(origin.getStudentId()== sessionStudentId) {
                ideaMapper.deleteIdeaComment(ideaCommentDto.getCommentId());
            }else {
                throw new RuntimeException("댓글 삭제 권한이 없습니다.");
            }
    }
    // 좋아요
    public void toggleIdeaLike(LikeDto likeDto) {
        boolean alreadyLiked = ideaMapper.isLikedIdea(likeDto);
        if(alreadyLiked) {
            ideaMapper.deleteIdeaLike(likeDto); // 눌렀으면 삭제
        }else {
            ideaMapper.insertIdeaLike(likeDto); // 안눌렀으면 추가
        }
    }
    // ✅ 현재 아이디어의 좋아요 수 조회
    public int getIdeaLikeCount(int ideaId) {
        return ideaMapper.countIdeaLike(ideaId);
    }
    // ✅ 로그인한 사용자가 이 아이디어에 좋아요를 눌렀는지 여부
    public boolean isIdeaLikedByUser(LikeDto likeDto) {
        return ideaMapper.isLikedIdea(likeDto);
    }
    
    //진행중 아이디어 뽑아오기
    public List<IdeaDto> selectActiveIdeas() {
        return ideaMapper.selectActiveIdeas();
    }

    public List<IdeaDto> selectUpcomingIdeas() {
        return ideaMapper.selectUpcomingIdeas();
    }
    public List<IdeaDto> selectPopularIdeas() {
        return ideaMapper.selectPopularIdeas();
    }

    public void applyIdeaParticipation(IdeaParticipationDto dto) {
        boolean alreadyParticipated = ideaMapper.hasParticipatedIdea(dto.getIdeaId(), dto.getStudentId());
        System.out.println("참여 중복 여부: " + alreadyParticipated);
        if (alreadyParticipated) {
            ideaMapper.deleteIdeaParticipation(dto);
            
        } else {
            ideaMapper.insertIdeaParticipation(dto);
            System.out.println("❗ 이미 참여했음, insert 안 함");
        }
    }

    public boolean hasParticipatedIdea(int ideaId, int studentId){
        return ideaMapper.hasParticipatedIdea(ideaId, studentId);
    }
   
    public void deleteIdeaParticipation(IdeaParticipationDto ideaId) {
        ideaMapper.deleteIdeaParticipation(ideaId);
    }

    public List<MyIdeaDto> selectMyIdeas(int studentId) {
        return ideaMapper.selectMyIdeas(studentId);
    }

    public MyIdeaSummaryDto selectMySummary(int studentId) {
        return ideaMapper.selectMyIdeaSummary(studentId);
    }

    public List<AdminNoticeDto> selectStudentNoticeList() {
        return ideaMapper.selectStudentNoticeList();
    }
    public AdminNoticeDto selectStudentNoticeDetail(int noticeId) {
        return ideaMapper.selectStudentNoticeDetail(noticeId);
    }
    public List<MyParticipationIdeaDto> selectMyParticipatedIdeas(int studentId) {
        return ideaMapper.selectMyParticipatedIdeas(studentId);
    }

  
}

  















    // // 이미지 저장 메서드
    // public String saveIdeaImage(byte[] buffer, String originalFilename, String studentId) {
    //     // 폴더 구분용으로 "student" 라는 카테고리 사용
    //     String actorCate = "student";
    
    //     // 실제 저장될 파일 경로 (예: /Users/사용자/uploadFiles/student/3/)
    //     String dirPath = fileRootPath + "/" + actorCate + "/" + studentId + "/";
    //     File dir = new File(dirPath);
    //     if (!dir.exists()) {
    //         dir.mkdirs(); // 폴더가 없으면 생성
    //     }
    
    //     // 날짜 기반 + UUID + timestamp 로 고유한 파일명 생성
    //     SimpleDateFormat sdf = new SimpleDateFormat("yyyy_MM_dd");
    //     String fileName = sdf.format(new Date()) + "_" + UUID.randomUUID() + "_" + System.currentTimeMillis();
    
    //     // 확장자 추출 및 파일명 완성 (예: .jpg)
    //     String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
    //     fileName += ext;
    
    //     // 이미지 저장 (thumbnail 사용해 리사이징 가능)
    //     try {
    //         ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer);
    //         Thumbnails.of(inputStream)
    //                   .scale(1.0) // 크기 그대로
    //                   .toFile(dirPath + fileName); // 실제 파일 저장
    //     } catch (IOException e) {
    //         e.printStackTrace(); // 오류 로그 출력
    //     }
    
    //     // 📌 웹에서 접근 가능한 경로 리턴
    //     // ex) "/uploadFiles/student/3/파일명.jpg"
    //     return "/uploadFiles/" + actorCate + "/" + studentId + "/" + fileName;
    // }


    // public List<IdeaDto> selectPopularIdeaTop3() {
    // return ideaMapper.selectPopularIdeaTop3();
    // }

    // public List<IdeaDto> selectUpcomingIdeas() {
    //     return ideaMapper.selectUpcomingIdeas();
    // }

    // public List<IdeaDto> selectActiveIdeas() {
    //     return ideaMapper.selectActiveIdeas();
    // }

    // // 공지사항은 따로 공지 서비스가 있다면 거기서 가져와도 됨
    // public List<AdminNoticeDto> selectRecentNoticeList() {
    //     return ideaMapper.selectRecentNoticeList();
    // }
    // // ✅ 좋아요 추가
    // public void insertIdeaLike(int ideaId, int studentId) {
    //     // 중복 확인
    //     int count = ideaMapper.checkUserLiked(ideaId, studentId);
    //     if(count == 0) {
    //         ideaMapper.insertIdeaLike(ideaId, studentId);
    //     }
    // }

    // // 좋아요 삭제
    // public void deleteIdealike(int ideaId, int studentId) {
    //     ideaMapper.deleteIdeaLike(ideaId, studentId);
    // }

    // // 좋아요 수 조회
    // public int countIdeaLike(int ideaId) {
    //     return ideaMapper.countIdeaLike(ideaId);
    // }
    // // 좋아요 눌렀는지 확인
    // public boolean hasUserLiked(int ideaId, int studentId) {
    //     return ideaMapper.checkUserLiked(ideaId, studentId) > 0;
    // }

    // public void toggleLike(int ideaId, int studentId) {
    //     boolean hasLiked = ideaMapper.checkUserLiked(ideaId, studentId) > 0;
    //     if(hasLiked) {
    //         ideaMapper.deleteIdeaLike(ideaId, studentId);
    //     }else {
    //         ideaMapper.insertIdeaLike(ideaId, studentId);
    //     }
    // }

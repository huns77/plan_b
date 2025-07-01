package com.choongang.univ.residence.community.mapper;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.residence.community.dto.ResidenceCommunityAllArticleLogDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityAllCommentOnArticleLogDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleIdAndUserNicknameOn1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleIdAndUserNicknameOn2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleIdAndUserNicknameOn3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityUserDto;

@Mapper
public interface ResidenceCommunitySqlMapper {

    public int checkRegisterConditionForUnivId(int userId);
    
    public int checkUserIdForResidenceCommunity(int userId);
    // 중복 입력 방지를 위한 카운트 체크

    public void residenceCommunityUserInfoSettings
    (@Param("userId") int userId, @Param("registerCondition") int registerCondition);
    // registerCondition 은 VALUES 에 들어가는 세 번째 매개변수?? 인데, 기본값으로 1로 설정할 예정
    // (회원 가입 설정 테스트를 위함)
    // 중복 입력 방지 코드를 이중으로 걸어 놓았음
    
    public void applyResidenceCommunityUserInfoSettingChanged
    (@Param("userId") int userId, @Param("registerCondition") int registerCondition);

    public void registerResidenceCommunityUserAndInsertUserInformation(ResidenceCommunityUserDto residenceCommunityUserDto);

    public void activateResidenceCommunityMemberCondition(int userId);

    public int checkResidenceCommunityUser(int userId);

    public int checkConditionAboutCommunityRegister(int userId);

    public ResidenceCommunityUserDto findUserInformationByUserId(int userId);

    public void editUserInformationByUserId(ResidenceCommunityUserDto residenceCommunityUserDto);

    public int countsOfBoard();

    public ResidenceCommunityBoardDto findBoardInfo(int boardId);

    public List<ResidenceCommunityBoardDto> findAllBoardInfos();

    public List<ResidenceCommunityArticleOf1stBoardDto> get1stBoardArticleListForMainPage();

    public List<ResidenceCommunityArticleOf2ndBoardDto> get2ndBoardArticleListForMainPage();

    public List<ResidenceCommunityArticleOf1stBoardDto> get1stTopicCardArticleListForMainPage();

    public List<ResidenceCommunityArticleOf1stBoardDto> get2ndTopicCardArticleListForMainPage();

    public int totalCommentCountForArticleOn1stBoard(int articleId);

    public int totalCommentCountForArticleOn2ndBoard(int articleId);

    public int totalCommentCountForArticleOn3rdBoard(int articleId);

    public List<ResidenceCommunityArticleOf1stBoardDto> get1stBoardArticleListForPage
    (@Param("searchOption") String searchOption, @Param("searchWord") String searchWord,
    @Param("startingPointOfArticleId") int startingPointOfArticleId, @Param("articleCountForPage") int articleCountForPage);

    public List<ResidenceCommunityArticleOf2ndBoardDto> get2ndBoardArticleListForPage
    (@Param("searchOption") String searchOption, @Param("searchWord") String searchWord,
    @Param("startingPointOfArticleId") int startingPointOfArticleId, @Param("articleCountForPage") int articleCountForPage);

    public List<ResidenceCommunityArticleOf3rdBoardDto> get3rdBoardArticleListForPage
    (@Param("searchOption") String searchOption, @Param("searchWord") String searchWord,
    @Param("startingPointOfArticleId") int startingPointOfArticleId, @Param("articleCountForPage") int articleCountForPage);

    public int getArticleCountOf1stBoard(@Param("searchOption") String searchOption, @Param("searchWord") String searchWord);

    public int getArticleCountOf2ndBoard(@Param("searchOption") String searchOption, @Param("searchWord") String searchWord);

    public int getArticleCountOf3rdBoard(@Param("searchOption") String searchOption, @Param("searchWord") String searchWord);

    public void writeArticleOn1stBoard(ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto);

    public void writeArticleOn2ndBoard(ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto);

    public void writeArticleOn3rdBoard(ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto);

    public void writeLogAboutArticle(ResidenceCommunityAllArticleLogDto residenceCommunityAllArticleLogDto);
    // int boardId, int articleId, int userId, LocalDateTime createdAt

    public ResidenceCommunityArticleOf1stBoardDto getArticleFrom1stBoardByArticleId(int articleId);

    public ResidenceCommunityArticleOf2ndBoardDto getArticleFrom2ndBoardByArticleId(int articleId);

    public ResidenceCommunityArticleOf3rdBoardDto getArticleFrom3rdBoardByArticleId(int articleId);

    public ResidenceCommunityArticleOf1stBoardDto getPreviousArticleOn1stBoardByArticleId(int articleId);

    public ResidenceCommunityArticleOf1stBoardDto getNextArticleOn1stBoardByArticleId(int articleId);

    public ResidenceCommunityArticleOf2ndBoardDto getPreviousArticleOn2ndBoardByArticleId(int articleId);

    public ResidenceCommunityArticleOf2ndBoardDto getNextArticleOn2ndBoardByArticleId(int articleId);

    public ResidenceCommunityArticleOf3rdBoardDto getPreviousArticleOn3rdBoardByArticleId(int articleId);

    public ResidenceCommunityArticleOf3rdBoardDto getNextArticleOn3rdBoardByArticleId(int articleId);

    public void editArticleOn1stBoardByArticleId(ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto);

    public void editArticleOn2ndBoardByArticleId(ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto);

    public void editArticleOn3rdBoardByArticleId(ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto);

    public void deleteArticleOn1stBoardByArticleId(int articleId);

    public void deleteArticleOn2ndBoardByArticleId(int articleId);

    public void deleteArticleOn3rdBoardByArticleId(int articleId);

    public void writeCommentOnArticleOn1stBoard(ResidenceCommunityCommentOf1stBoardDto residenceCommunityCommentOf1stBoardDto);

    public void writeCommentOnArticleOn2ndBoard(ResidenceCommunityCommentOf2ndBoardDto residenceCommunityCommentOf2ndBoardDto);

    public void writeCommentOnArticleOn3rdBoard(ResidenceCommunityCommentOf3rdBoardDto residenceCommunityCommentOf3rdBoardDto);
    
    public int checkUserOrderOfCommentExistsOn1stBoard(int articleId);
    
    public int checkMyUserOrderOfCommentExistsOn1stBoard
    (@Param("articleId") int articleId, @Param("userId") int userId);
    
    public int findMaxUserOrderOfCommentIdOn1stArticle(int articleId);
    
    public void createNewCommentUserOrderIdAndWriteUserOrderLogOn1stArticle
    (ResidenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto);
    
    public int findMyUserOrderOfCommentIdOn1stArticle
    (@Param("articleId") int articleId, @Param("userId") int userId);
    
    public void useMyCommentUserOrderIdAndWriteUserOrderLogOn1stArticle
    (ResidenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto residenceCommunityCommentOfUserOrderLogInfoOf1stBoardDto);

    
    public int checkUserOrderOfCommentExistsOn2ndBoard(int articleId);
    
    public int checkMyUserOrderOfCommentExistsOn2ndBoard
    (@Param("articleId") int articleId, @Param("userId") int userId);
    
    public int findMaxUserOrderOfCommentIdOn2ndArticle(int articleId);
    
    public void createNewCommentUserOrderIdAndWriteUserOrderLogOn2ndArticle
    (ResidenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto);
    
    public int findMyUserOrderOfCommentIdOn2ndArticle
    (@Param("articleId") int articleId, @Param("userId") int userId);
    
    public void useMyCommentUserOrderIdAndWriteUserOrderLogOn2ndArticle
    (ResidenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto residenceCommunityCommentOfUserOrderLogInfoOf2ndBoardDto);

    public int checkUserOrderOfCommentExistsOn3rdBoard(int articleId);
    
    public int checkMyUserOrderOfCommentExistsOn3rdBoard
    (@Param("articleId") int articleId, @Param("userId") int userId);
    
    public int findMaxUserOrderOfCommentIdOn3rdArticle(int articleId);
    
    public void createNewCommentUserOrderIdAndWriteUserOrderLogOn3rdArticle
    (ResidenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto);
    
    public int findMyUserOrderOfCommentIdOn3rdArticle
    (@Param("articleId") int articleId, @Param("userId") int userId);
    
    public void useMyCommentUserOrderIdAndWriteUserOrderLogOn3rdArticle
    (ResidenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto residenceCommunityCommentOfUserOrderLogInfoOf3rdBoardDto);

    public void writeLogAboutCommentOnArticle(ResidenceCommunityAllCommentOnArticleLogDto residenceCommunityAllCommentOnArticleLogDto);

    public void updateCommentOfCommentIdOnArticleOn1stBoardWhenItIsMainComment(int id);

    public void updateCommentOfCommentIdOnArticleOn1stBoardWhenItIsCommentOfComment
    (@Param("id") int id, @Param("commentId") int commentId);

    public void updateCommentOfCommentIdOnArticleOn2ndBoardWhenItIsMainComment(int id);

    public void updateCommentOfCommentIdOnArticleOn2ndBoardWhenItIsCommentOfComment
    (@Param("id") int id, @Param("commentId") int commentId);

    public void updateCommentOfCommentIdOnArticleOn3rdBoardWhenItIsMainComment(int id);

    public void updateCommentOfCommentIdOnArticleOn3rdBoardWhenItIsCommentOfComment
    (@Param("id") int id, @Param("commentId") int commentId);

    public List<ResidenceCommunityCommentOf1stBoardDto> get1stBoardCommentListOnArticle(int articleId);

    public List<ResidenceCommunityCommentOf2ndBoardDto> get2ndBoardCommentListOnArticle(int articleId);

    public List<ResidenceCommunityCommentOf3rdBoardDto> get3rdBoardCommentListOnArticle(int articleId);

    public ResidenceCommunityCommentOf1stBoardDto getCommentDtoOn1stBoardByBoardIdAndArticleIdAndCommentId
    (@Param("articleId") int articleId, @Param("commentId") int commentId);

    public ResidenceCommunityCommentOf2ndBoardDto getCommentDtoOn2ndBoardByBoardIdAndArticleIdAndCommentId
    (@Param("articleId") int articleId, @Param("commentId") int commentId);

    public ResidenceCommunityCommentOf3rdBoardDto getCommentDtoOn3rdBoardByBoardIdAndArticleIdAndCommentId
    (@Param("articleId") int articleId, @Param("commentId") int commentId);

    public void editCommentContentOnArticleByCommentIdOn1stBoard(ResidenceCommunityCommentOf1stBoardDto residenceCommunityCommentOf1stBoardDto);

    public void editCommentContentOnArticleByCommentIdOn2ndBoard(ResidenceCommunityCommentOf2ndBoardDto residenceCommunityCommentOf2ndBoardDto);

    public void editCommentContentOnArticleByCommentIdOn3rdBoard(ResidenceCommunityCommentOf3rdBoardDto residenceCommunityCommentOf3rdBoardDto);

    public void deleteCommentOnArticleOn1stBoard(int commentId);

    public void deleteCommentOnArticleOn2ndBoard(int commentId);

    public void deleteCommentOnArticleOn3rdBoard(int commentId);

    public void deleteMyResidenceCommunityUserInformation(int residenceStudentId);

    public void deactivateResidenceCommunityMemberCondition(int userId);

}

// [ explanations ]

// checkResidenceCommunityUser(int userId) 로 기숙사 회원인지 검증 (1 이상일 시 기숙사 회원)

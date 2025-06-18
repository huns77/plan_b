package com.choongang.univ.residence.community.mapper;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.residence.community.dto.ResidenceCommunityAllArticleLogDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityAllCommentOnArticleLogDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityArticleOf3rdBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf1stBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf2ndBoardDto;
import com.choongang.univ.residence.community.dto.ResidenceCommunityCommentOf3rdBoardDto;

@Mapper
public interface ResidenceCommunitySqlMapper {

    public int checkResidenceCommunityUser(int userId);

    public int checkConditionForCommunityRegister(int userId);

    public int countsOfBoard();

    public ResidenceCommunityBoardDto findBoardInfo(int boardId);

    public List<ResidenceCommunityBoardDto> findAllBoardInfos();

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

    public void editArticleOn1stBoardByArticleId(ResidenceCommunityArticleOf1stBoardDto residenceCommunityArticleOf1stBoardDto);

    public void editArticleOn2ndBoardByArticleId(ResidenceCommunityArticleOf2ndBoardDto residenceCommunityArticleOf2ndBoardDto);

    public void editArticleOn3rdBoardByArticleId(ResidenceCommunityArticleOf3rdBoardDto residenceCommunityArticleOf3rdBoardDto);

    public void deleteArticleOn1stBoardByArticleId(int articleId);

    public void deleteArticleOn2ndBoardByArticleId(int articleId);

    public void deleteArticleOn3rdBoardByArticleId(int articleId);

    public void writeCommentOnArticleOn1stBoard(ResidenceCommunityCommentOf1stBoardDto residenceCommunityCommentOf1stBoardDto);

    public void writeCommentOnArticleOn2ndBoard(ResidenceCommunityCommentOf2ndBoardDto residenceCommunityCommentOf2ndBoardDto);

    public void writeCommentOnArticleOn3rdBoard(ResidenceCommunityCommentOf3rdBoardDto residenceCommunityCommentOf3rdBoardDto);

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

}

// [ explanations ]

// checkResidenceCommunityUser(int userId) 로 기숙사 회원인지 검증 (1 이상일 시 기숙사 회원)

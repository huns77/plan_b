package com.choongang.univ.barrierfree.linku.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.barrierfree.linku.dto.LinkuArticleDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuCategoryDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuCommentDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuFileArticleDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuNoticeDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;

@Mapper
public interface LinkuSqlMapper {

    public void createNickname(LinkuStudentDto linkuStudentDto);

    // 학생 ID로 장애학생 ID 가져오기
    Integer selectDisabledStudentIdByStudentId(int findStdId);

    // 닉네임 등록
    public void insertLinkuNickname(LinkuStudentDto linkuStudentDto);

    // 글쓰기 등록
    public void createArticle(LinkuArticleDto linkuArticleDto);

    // 카테고리 조회
    List<LinkuCategoryDto> selectAllCategory();

    // 글조회(오름차순)
    public List<LinkuArticleDto> findAll(
        @Param("searchOption") String searchOption,
        @Param("searchWord") String searchWord);

    // 글조회(내림차순)
    public List<LinkuArticleDto> findAllAsc();

    // 학생아이디찾기
    public LinkuStudentDto findStudentById(int id);

    // 특정 글찾기
    public LinkuArticleDto findLinkuArticleDto(int id);

    // 특정글 조회수 증가
    public void increaseReadCount(int id);

    // 특정글 삭제
    public void deleteArticleById(int id);

    // 업데이트시 아이디 찾기
    public void updateArticleById(LinkuArticleDto linkuArticleDto);

    // 파일 업데이트시 아이디 찾기
    public void deleteFilesByArticleId(int articleId);

    // 좋아요 넣기
    public void insertArticleLike(@Param("linkuStudentId") int linkuStudentId, @Param("articleId") int articleId);

    // 좋아요 수 확인
    public int selectArticleLikeCount(int articleId);

    // 좋아요 중복 확인
    public int isArticleLikedByStudent(@Param("linkuStudentId") int linkuStudentId, @Param("articleId") int articleId);

    // 댓글 등록
    public void insertComment(LinkuCommentDto linkuCommentDto);

    // 좋아요 삭제 (토글용)
    public void deleteArticleLike(@Param("linkuStudentId") int linkuStudentId, @Param("articleId") int articleId);


    // 댓글 목록
    public List<LinkuCommentDto> findCommentByArticleId(int linkuArticleId);

    // 닉네임으로 
    public String selectNicknameByUserId(int dsStudentId);

    //장애학생번호로 학생찾기
    public LinkuStudentDto findStudentByDsStudentId(@Param("dsStudentId") int dsStudentId);

    // 댓글 삭제
    public void deleteCommentById(int id);

    // 댓글 수정
    public void updateComment(LinkuCommentDto linkuCommentDto);

    // 특정 댓글 조회
    public LinkuCommentDto findCommentById(int id);

    //댓글 수 가져오기
    public int getCommentCountByArticleId(int articleId);

    //좋아요 수 가져오기
    public int getArticleLikeCountByArticleId(int articleId);

    // 학생아이디로 게시글 찾기
    public List<LinkuArticleDto> findArticlesByStudentId(int studentId);

    // 학생아이디로 좋아요한 게시글 찾기
    public List<LinkuArticleDto> findLikedArticlesByStudentId(int studentId);

    // 좋아요 top3 조회
    public List<LinkuArticleDto> findTop3PopularArticlesByLikes();

    // 전체 게시글 수 구하기
    public int getTotalArticleCount(@Param("searchOption") String searchOption,@Param("searchWord") String searchWord);

    // 페이징 처리된 게시글 목록 가져오기
    public List<LinkuArticleDto> findArticlesByPaging(@Param("offset") int offset, @Param("pageSize") int pageSize,  @Param("sort") String sort, @Param("searchOption") String searchOption, @Param("searchWord") String searchWord) ;

    // top3글 찾기
    List<LinkuArticleDto> findArticlesByPagingExcludingTop3();

    // 공지사항 등록
    public void insertLinkuNotice(LinkuNoticeDto noticeDto);

    // 공지사항 목록
    public List<LinkuNoticeDto> findAllLinkuNotices();

    // 공지사항 조회
    public LinkuNoticeDto findNoticeById(int id);

    // 공지사항 목록 오름차순(가장 오래된 순)
    public List<LinkuNoticeDto> findAllLinkuNoticesAsc();

    // 공지사항 조회수 증가
    public void increaseNoticeReadCount(int id);

    // 공지사항 삭제
    public void deleteNoticeById(int id);

    public void updateNoticeById(LinkuNoticeDto linkuNoticeDto);
    
    //카테고리 가져오기
    public List<LinkuArticleDto> findArticlesByCategoryPaging(@Param("categoryId") int categoryId, @Param("offset") int offset, @Param("limit") int limit, @Param("sort") String sort);

    public List<LinkuArticleDto> findTop3PopularArticlesByCategory(int categoryId);

    public int getTotalArticleCountByCategory(int categoryId);

    public List<Map<String, Object>> selectAllCategoryRaw();

    public void insertLinkuFileArticle(LinkuFileArticleDto fileArticleDto);

    public List<LinkuFileArticleDto> selectAllLinkuPictures();

    public List<LinkuFileArticleDto> getLinkuFileArticleByArticleId(int articleId);

    public List<LinkuFileArticleDto> selectLinkuPicturesByPaging(@Param("offset") int offset, @Param("pageSize") int pageSize);

    public int getTotalLinkuPicturesCount();

    // 카테고리 id로 카테고리 정보 조회
    public LinkuCategoryDto findCategoryById(int id);

    public List<Map<String, Object>> getFileArticleWithMetaByPaging (@Param("offset") int offset, @Param("pageSize") int pageSize, @Param("sort") String sort);

    public List<Map<String, Object>> getFileArticleWithMetaByPaging(Map<String, Object> paramMap);

    public List<LinkuArticleDto> findLikedArticlesByStudentIdPaging(@Param("studentId") int studentId, @Param("offset") int offset, @Param("pageSize") int pageSize, @Param("sort") String sort);

    public int getTotalLikedArticlesCountByStudentId(int studentId);

    // 특정 학생이 작성한 글 수 반환
    public int getMyArticleCount(int studentId);

    // 특정 학생이 작성한 댓글 수 반환
    public int getMyCommentCount(int studentId);

    // 특정 학생이 찜한 글 수 반환
    public int getMyFavoriteCount(int studentId);

}

package com.choongang.univ.barrierfree.community.notice.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;
import com.choongang.univ.barrierfree.community.notice.dto.NoticeAttachmentDto;
import com.choongang.univ.barrierfree.community.notice.mapper.BarrierfreeNoticeSqlMapper;

@Service
public class BarrierfreeNoticeServiceImpl {

    @Autowired
    private BarrierfreeNoticeSqlMapper noticeSqlMapper;
    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    public void writeNotice(BarrierfreeNoticeDto noticeDto) {
        noticeSqlMapper.createNotice(noticeDto);

        int generatedId = noticeDto.getId();
        System.out.println("생성된 공지사항 ID: " + generatedId);
    }

    // 글 삭제
    public void deleteNotice(int id) {
        noticeSqlMapper.deleteNoticeById(id);
    }

    // 글 수정
    public void updateNotice(BarrierfreeNoticeDto noticeDto) {
        noticeSqlMapper.updateNoticeById(noticeDto);
    }

    public BarrierfreeNoticeDto getNotice(int id) {

        noticeSqlMapper.increasesReadCount(id);

        return noticeSqlMapper.findNoticeById(id);
    }

    public BarrierfreeNoticeDto getPrevNotice(int id) {
        return noticeSqlMapper.findPrevNotice(id);
    }

    public BarrierfreeNoticeDto getNextNotice(int id) {
        return noticeSqlMapper.findNextNotice(id);
    }

    // 리스트 페이징 + 검색 조건
    public List<BarrierfreeNoticeDto> getNoticeList(int offset, int limit, String searchOption, String searchWord) {

        List<BarrierfreeNoticeDto> noticeDtoList = noticeSqlMapper.findNoticeList(offset, limit, searchOption,
                searchWord);

        return noticeDtoList;
    }

    public List<Map<String, Object>> getTopNotices() {
        List<Map<String, Object>> result = new ArrayList<>();

        List<BarrierfreeNoticeDto> topNoticesDto = noticeSqlMapper.findTopNotices();

        for (BarrierfreeNoticeDto topNotice : topNoticesDto) {
            List<NoticeAttachmentDto> attachments = noticeSqlMapper.selectAttachmentsByNoticeId(topNotice.getId());

            Map<String, Object> noticeWithAttachments = new HashMap<>();
            noticeWithAttachments.put("notice", topNotice);
            noticeWithAttachments.put("attachments", attachments);

            result.add(noticeWithAttachments); // List에 추가
        }
        return result;
    }

    // 총 개수 계산 + 검색 조건
    public int getNoticeTotalCount(String searchOption, String searchWord) {
        return noticeSqlMapper.countNotice(searchOption, searchWord);
    }

    /////////////////////// wqweqweqweqwe//////////////////qweqweqwe////////////////////////

    // 파일 저장 폴더 생성 및 파일명 설정
    public String makeFileLocation(byte[] buffer, String originalFilename) {
        // 파일 저장 위치 경로 (카테고리 번호별로 폴더 생성)
        String fileDirPathString = fileRootPath + "/notice/";

        File fileDirPath = new File(fileDirPathString);
        if (!fileDirPath.exists()) {
            fileDirPath.mkdirs(); // 폴더가 없으면 생성
        }

        // 파일명 생성 (예: 2025_06_12_93d320ab-e2d7-47d8-8749-cc4a2802c8c8_1749698591131.png)
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd");
        String fileNameByDate = simpleDateFormat.format(new Date());

        String uuid = UUID.randomUUID().toString();
        long currentTime = System.currentTimeMillis();
        String fileNameByUUIDAndTime = uuid + "_" + currentTime;

        String fileName = fileNameByDate + "_" + fileNameByUUIDAndTime;
        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        fileName += ext;

        // 파일 저장
        File outputFile = new File(fileDirPathString + fileName);
        try (FileOutputStream fos = new FileOutputStream(outputFile)) {
            fos.write(buffer); // 파일 데이터 쓰기
            fos.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("📂 저장 위치: " + fileDirPathString + fileName);
        return fileName; // 저장된 파일명 반환
    }

    public List<NoticeAttachmentDto> getAttachmentsByNoticeId(int noticeId) {
        return noticeSqlMapper.selectAttachmentsByNoticeId(noticeId);
    }

    public void saveAttachment(NoticeAttachmentDto attachmentDto) {
        noticeSqlMapper.insertNoticeAttachment(attachmentDto); // 매퍼 호출
    }

    public List<NoticeAttachmentDto> getNoticeAttachments(int noticeId) {
        return noticeSqlMapper.findNoticeAttachmentsByNoticeId(noticeId);
    }

    public void deleteAttachmentById(int id) {
        // DB에서 삭제
        noticeSqlMapper.deleteAttachmentById(id); // MyBatis에 쿼리 작성 필요
        // 실제 파일도 삭제하려면 filePath도 조회해서 삭제
    }

}

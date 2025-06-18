package com.choongang.univ.barrierfree.community.notice.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Member;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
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
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;
import com.choongang.univ.barrierfree.community.notice.dto.NoticeAttachmentDto;
import com.choongang.univ.barrierfree.community.notice.mapper.BarrierfreeNoticeSqlMapper;

import net.coobird.thumbnailator.Thumbnails;

@Service
public class BarrierfreeNoticeServiceImpl {

    @Autowired
    private BarrierfreeNoticeSqlMapper noticeSqlMapper;
    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    public void writeNotice(BarrierfreeNoticeDto noticeDto) {
        noticeSqlMapper.createNotice(noticeDto);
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
    
    public List<BarrierfreeNoticeDto> getTopNotices() {
        List<BarrierfreeNoticeDto> topNotices = noticeSqlMapper.findTopNotices();
        return topNotices;
    }

    // 총 개수 계산 + 검색 조건
    public int getNoticeTotalCount(String searchOption, String searchWord) {
        return noticeSqlMapper.countNotice(searchOption, searchWord);
    }

    /////////////////////// wqweqweqweqwe//////////////////qweqweqwe////////////////////////

    public void registerNoticeWithAttachments(BarrierfreeNoticeDto noticeDto, List<MultipartFile> files)
            throws IOException {
        noticeSqlMapper.insertNotice(noticeDto); // 글 저장 → id 생성됨

        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                String savedFileName = saveFile(file.getBytes(), file.getOriginalFilename(), noticeDto.getId());
                String relativePath = "notice/" + noticeDto.getId() + "/" + savedFileName;

                // 첨부파일 DTO 생성 및 insert
                NoticeAttachmentDto attachDto = new NoticeAttachmentDto();
                attachDto.setNoticeId(noticeDto.getId());
                attachDto.setFilePath(relativePath);
                attachDto.setFileName(file.getOriginalFilename());

                noticeSqlMapper.insertNoticeAttachment(attachDto);
            }
        }
    }

    private String saveFile(byte[] buffer, String originalFilename, int noticeId) {
        String dirPath = fileRootPath + "/notice/" + noticeId + "/";
        File dir = new File(dirPath);
        if (!dir.exists())
            dir.mkdirs();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy_MM_dd");
        String date = sdf.format(new Date());

        String uuid = UUID.randomUUID().toString();
        long time = System.currentTimeMillis();
        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        String fileName = date + "_" + uuid + "_" + time + ext;

        try (ByteArrayInputStream in = new ByteArrayInputStream(buffer)) {
            Thumbnails.of(in).scale(1.0).toFile(dirPath + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return fileName;
    }

    public List<NoticeAttachmentDto> getAttachmentsByNoticeId(int noticeId) {
        return noticeSqlMapper.selectAttachmentsByNoticeId(noticeId);
    }

}

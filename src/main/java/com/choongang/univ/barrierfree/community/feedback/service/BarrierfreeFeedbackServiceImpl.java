package com.choongang.univ.barrierfree.community.feedback.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.community.feedback.dto.BarrierfreeFeedbackDto;
import com.choongang.univ.barrierfree.community.feedback.dto.FeedbackAttachmentDto;
import com.choongang.univ.barrierfree.community.feedback.mapper.BarrierfreeFeedbackSqlMapper;

import net.coobird.thumbnailator.Thumbnails;

@Service
public class BarrierfreeFeedbackServiceImpl {
    @Autowired
    private BarrierfreeFeedbackSqlMapper feedbackSqlMapper;
    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    public List<BarrierfreeFeedbackDto> getFeedbackListPage(int offset, int limit, String searchOption,
            String searchWord) {
        return feedbackSqlMapper.selectFeedbackListPage(offset, limit, searchOption, searchWord);
    }

    public int getFeedbackTotalCount(String searchOption, String searchWord) {
        return feedbackSqlMapper.countFeedback(searchOption, searchWord);
    }

    public void registerFeedbackWithAttachments(BarrierfreeFeedbackDto feedbackDto, List<MultipartFile> files)
            throws IOException {

        System.out.println(">>> registerFeedbackWithAttachments 호출됨");
        System.out.println("DTO: " + feedbackDto);

        feedbackSqlMapper.insertFeedback(feedbackDto); // 글 저장 → id 생성됨

        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                String savedFileName = saveFile(file.getBytes(), file.getOriginalFilename(), feedbackDto.getId());
                String relativePath = "feedback/" + feedbackDto.getId() + "/" + savedFileName;

                // 첨부파일 DTO 생성 및 insert
                FeedbackAttachmentDto attachDto = new FeedbackAttachmentDto();
                attachDto.setFeedbackId(feedbackDto.getId());
                attachDto.setFilePath(relativePath);
                attachDto.setFileName(file.getOriginalFilename());

                feedbackSqlMapper.insertFeedbackAttachment(attachDto);
            }
        }
    }

    public BarrierfreeFeedbackDto getFeedback(int id) {

        return feedbackSqlMapper.findFeedbackById(id);
    }

    private String saveFile(byte[] buffer, String originalFilename, int feedbackId) {
        String dirPath = fileRootPath + "/feedback/" + feedbackId + "/";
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

    public List<FeedbackAttachmentDto> getAttachmentsByFeedbackId(int feedbackId) {
        return feedbackSqlMapper.selectAttachmentsByFeedbackId(feedbackId);
    }
}

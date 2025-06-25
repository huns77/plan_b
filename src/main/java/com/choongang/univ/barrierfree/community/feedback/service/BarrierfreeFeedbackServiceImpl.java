package com.choongang.univ.barrierfree.community.feedback.service;

import java.io.ByteArrayInputStream;
import java.io.File;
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
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.community.feedback.dto.BarrierfreeFeedbackAnswer;
import com.choongang.univ.barrierfree.community.feedback.dto.BarrierfreeFeedbackDto;
import com.choongang.univ.barrierfree.community.feedback.dto.FeedbackAttachmentDto;
import com.choongang.univ.barrierfree.community.feedback.mapper.BarrierfreeFeedbackSqlMapper;
import com.choongang.univ.portal.dto.StudentDto;

import net.coobird.thumbnailator.Thumbnails;

@Service
public class BarrierfreeFeedbackServiceImpl {
    @Autowired
    private BarrierfreeFeedbackSqlMapper feedbackSqlMapper;
    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    public List<Map<String, Object>> getFeedbackListPage(int offset, int limit, String searchOption,
            String searchWord) {
        List<Map<String, Object>> dataList = new ArrayList<>();
        List<BarrierfreeFeedbackDto> feedbackDtoList = feedbackSqlMapper.selectFeedbackListPage(offset, limit,
                searchOption, searchWord);

        for (BarrierfreeFeedbackDto feedbackDto : feedbackDtoList) {
            Map<String, Object> map = new HashMap<>();
            boolean isAnswered = feedbackSqlMapper.existsAnswerByFeedbackId(feedbackDto.getId());

            StudentDto student = feedbackSqlMapper.findStudentById(feedbackDto.getStudentId());

            map.put("studentName", student != null ? student.getName() : "알 수 없음");
            map.put("feedbackDto", feedbackDto);
            map.put("isAnswered", isAnswered); // true/false

            dataList.add(map);
        }

        return dataList;
    }

    public int getFeedbackTotalCount(String searchOption, String searchWord) {
        return feedbackSqlMapper.countFeedback(searchOption, searchWord);
    }

    public void registerFeedbackWithAttachments(BarrierfreeFeedbackDto feedbackDto, List<MultipartFile> files)
            throws IOException {

        feedbackSqlMapper.insertFeedback(feedbackDto);

        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                String savedFileName = saveFile(file.getBytes(), file.getOriginalFilename(), feedbackDto.getId());
                String relativePath = "feedback/" + feedbackDto.getId() + "/" + savedFileName;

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

    public void updateFeedbackTitleAndContent(BarrierfreeFeedbackDto dto) {
        feedbackSqlMapper.updateFeedbackTitleAndContent(dto);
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

    public BarrierfreeFeedbackAnswer getAnswerByFeedbackId(int feedbackId) {
        return feedbackSqlMapper.selectAnswerByFeedbackId(feedbackId);
    }

    public void registerAnswer(BarrierfreeFeedbackAnswer answerDto) {
        feedbackSqlMapper.insertAnswer(answerDto);
    }

    public void deleteAnswer(int answerId) {
        feedbackSqlMapper.deleteAnswerById(answerId);
    }

    public void updateAnswer(BarrierfreeFeedbackAnswer answerDto) {
        feedbackSqlMapper.updateAnswer(answerDto);
    }

    public StudentDto getStudentById(int studentId) {
        return feedbackSqlMapper.findStudentById(studentId);
    }

    public void deleteFeedbackById(int id) {
        feedbackSqlMapper.deleteFeedback(id);
    }

    public List<Map<String, Object>> getStudentFeedbackListPage(int id, int offset, int limit, String searchOption,
            String searchWord) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        StudentDto student = feedbackSqlMapper.findStudentById(id);

        List<BarrierfreeFeedbackDto> feedbackDtoList = feedbackSqlMapper.selectStudentFeedbackListPage(id, offset,
                limit, searchOption, searchWord);

        for (BarrierfreeFeedbackDto feedbackDto : feedbackDtoList) {
            Map<String, Object> map = new HashMap<>();
            boolean isAnswered = feedbackSqlMapper.existsAnswerByFeedbackId(feedbackDto.getId());

            map.put("feedbackDto", feedbackDto);
            map.put("isAnswered", isAnswered);
            map.put("studentName", student.getName()); // student 대신 이름만 넣어도 됨
            map.put("studentId", student.getId());

            dataList.add(map);
        }

        return dataList;
    }

    public int getStudentFeedbackTotalCount(int id, String searchOption, String searchWord) {
        return feedbackSqlMapper.countStudentFeedback(id, searchOption, searchWord);
    }

    public BarrierfreeFeedbackDto getPrevFeedback(int id) {
        return feedbackSqlMapper.findPrevFeedback(id);
    }

    public BarrierfreeFeedbackDto getNextFeedback(int id) {
        return feedbackSqlMapper.findNextFeedback(id);
    }

}

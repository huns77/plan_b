package com.choongang.univ.residence.convenience.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.residence.convenience.dto.ResidenceConveniencePictureDto;
import com.choongang.univ.residence.convenience.mapper.ResidenceConvenienceSqlMapper;
import com.choongang.univ.residence.rental.dto.residenceRentalItemImageDTO;
import com.choongang.univ.residence.rental.mapper.residenceRentalMapper;

import net.coobird.thumbnailator.Thumbnails;

@Service
public class ResidenceConvenienceFileService {

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    @Autowired
    private ResidenceConvenienceSqlMapper repo;

    public void saveImage(int itemId, MultipartFile file) {
        try {
            byte[] buffer = file.getBytes();
            String originalFilename = file.getOriginalFilename();

            String uuid = UUID.randomUUID().toString();
            long currentTime = System.currentTimeMillis();
            String filename = uuid + "_" + currentTime;

            String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
            filename += ext;

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd/");
            String todayPath = sdf.format(new Date());

            String fullDirPath = fileRootPath + todayPath;
            File dir = new File(fullDirPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // 실제 파일 저장
            Thumbnails.of(new ByteArrayInputStream(buffer))
                    .scale(1.0)
                    .toFile(fullDirPath + filename);

            // DB 저장
            ResidenceConveniencePictureDto imageDTO = new ResidenceConveniencePictureDto();
            imageDTO.setConvenienceId(itemId);
            System.out.println("** itemId = " + itemId);
            imageDTO.setLink("/uploadFiles/" + todayPath + filename); // 웹에서 접근 가능한 상대 경로로 저장
            repo.saveImage(itemId, imageDTO);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void saveReviewImage(int reviewId, MultipartFile file) {
        try {
            byte[] buffer = file.getBytes();
            String originalFilename = file.getOriginalFilename();

            String uuid = UUID.randomUUID().toString();
            long currentTime = System.currentTimeMillis();
            String filename = uuid + "_" + currentTime;

            String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
            filename += ext;

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd/");
            String todayPath = sdf.format(new Date());

            String fullDirPath = fileRootPath + todayPath;
            File dir = new File(fullDirPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            Thumbnails.of(new ByteArrayInputStream(buffer))
                    .scale(1.0)
                    .toFile(fullDirPath + filename);

            // DB 저장
            Map<String, Object> params = new HashMap<>();
            params.put("reviewId", reviewId);
            params.put("link", "/uploadFiles/" + todayPath + filename);

            repo.insertReviewPicture(params);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

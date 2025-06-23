package com.choongang.univ.residence.rental.service;

import com.choongang.univ.residence.rental.dto.residenceRentalItemImageDTO;
import com.choongang.univ.residence.rental.mapper.residenceRentalMapper;
import net.coobird.thumbnailator.Thumbnails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

@Service
public class RentalFileService {

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    @Autowired
    private residenceRentalMapper rentalMapper;

    public void saveImage(MultipartFile file, int itemId) {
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
                    .toFile(fullDirPath + File.separator + filename);

            // DB 저장
            residenceRentalItemImageDTO imageDTO = new residenceRentalItemImageDTO();
            imageDTO.setItemId(itemId);
            imageDTO.setImgLink("/uploadFiles/" + todayPath + filename); // ✅ 웹 경로로 저장
            rentalMapper.saveRentalImage(imageDTO);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String saveDamageImage(MultipartFile file, int applyId) {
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

        // 이건 fileRootPath가 /로 끝나든 안 끝나든 항상 슬래시가 중복되거나 빠지지 않게 만들어줌.
        String fullDirPath = fileRootPath.endsWith("/") ? fileRootPath + todayPath : fileRootPath + "/" + todayPath;

        File dir = new File(fullDirPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // 썸네일 저장 (원본 이미지 그대로 저장)
        Thumbnails.of(new ByteArrayInputStream(buffer))
                  .scale(1.0)
                  .toFile(fullDirPath + filename);

        // 웹에서 접근 가능한 경로를 반환
        return "/uploadFiles/" + todayPath + filename;

    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}
}

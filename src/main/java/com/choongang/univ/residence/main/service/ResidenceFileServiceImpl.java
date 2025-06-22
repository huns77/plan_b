package com.choongang.univ.residence.main.service;

import net.coobird.thumbnailator.Thumbnails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.stream.Collectors;

@Service
public class ResidenceFileServiceImpl {

    @Autowired
    @Qualifier("fileRootPath")
    private String rootPath;

    @Autowired
    @Qualifier("taskExecutor")
    private ExecutorService taskExecutor;

    public List<String> saveImages(List<MultipartFile> files) {
        List<CompletableFuture<String>> futures = new ArrayList<>();

        for (MultipartFile file : files) {
            futures.add(saveImageAsync(file));
        }

        // 모든 비동기 작업 완료 후 결과 수집
        CompletableFuture<Void> allFutures = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));

        try {
            allFutures.get(); // 전체 완료 대기
            return futures.stream()
                    .map(CompletableFuture::join)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    // 비동기로 이미지 저장
    private CompletableFuture<String> saveImageAsync(MultipartFile file) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                byte[] buffer = file.getBytes();
                String originalFilename = file.getOriginalFilename();

                String uuid = UUID.randomUUID().toString();
                long currentTime = System.currentTimeMillis();
                String filename = uuid + "_" + currentTime;

                String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
                filename += ext;

                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd/");
                String todayPath = simpleDateFormat.format(new Date());

                String fullDirPath = rootPath + todayPath;
                File dir = new File(fullDirPath);
                if (!dir.exists()) {
                    dir.mkdirs();
                }

                Thumbnails.of(new ByteArrayInputStream(buffer))
                        .scale(1.0)
                        .toFile(fullDirPath + filename);

                return todayPath + filename;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }, taskExecutor); // taskExecutor를 사용하여 비동기 실행
    }
}
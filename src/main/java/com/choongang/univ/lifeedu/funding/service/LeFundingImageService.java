package com.choongang.univ.lifeedu.funding.service;



// import net.coobird.thumbnailator.Thumbnails;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.beans.factory.annotation.Qualifier;
// import org.springframework.stereotype.Service;


// import java.io.ByteArrayInputStream;
// import java.io.File;
// import java.io.IOException;
// import java.text.SimpleDateFormat;

// import java.util.Date;

// import java.util.UUID;

// @Service
// public class LeFundingImageService {

//     @Autowired
//     @Qualifier("fileRootPath")
//     private String fileRootPath;
//     // 위에 세 줄 작성하면 맥/linux/window마다 각각 경로로 저장됨

//     private String makePhotoLocation(byte[] buffer, String originalFilename, String id, String actorCate) {

//         // 아래 하이라이트 부분까지는 반드시 작성하고 뒤에 + 쪽은 본인이 설정한 경로로.
//         // 작성하지 않으면 기본 경로: 맥의 경우 /Users/사용자이름/uploadFiles에 바로 저장됨
//         String fileDirPathString = fileRootPath + "/" + actorCate + "/" + id + "/";

//         // 아래 처럼 작성하면 수업시간에 했던 것처럼 2025_06_11로 시작하는 파일명 생성되고 저장됨.
//         // 반드시 이렇게 할 필요는 없고 본인이 하고 싶은대로 해도됨.
//         File fileDirPath = new File(fileDirPathString);
//         if (!fileDirPath.exists()) {
//             fileDirPath.mkdirs();
//         }

//         SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd");
//         String fileNameByDate = simpleDateFormat.format(new Date());

//         String uuid = UUID.randomUUID().toString();
//         long currentTime = System.currentTimeMillis();
//         String fileNameByUUIDAndTime = uuid + "_" + currentTime;

//         String fileName = fileNameByDate + "_" + fileNameByUUIDAndTime;
//         String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
//         fileName += ext;

//         ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer);
//         try {
//             Thumbnails.of(inputStream).scale(1.0)
//                     .toFile(fileDirPathString + fileName);
//         } catch (IOException e) {
//             e.printStackTrace();
//         }

//         return fileName;
//     }
// }

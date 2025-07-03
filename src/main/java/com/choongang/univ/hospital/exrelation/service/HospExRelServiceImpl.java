package com.choongang.univ.hospital.exrelation.service;

import com.choongang.univ.hospital.dto.*;
import com.choongang.univ.hospital.exrelation.mapper.HospExRelSqlMapper;
import com.choongang.univ.portal.dto.StudentDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.coobird.thumbnailator.Thumbnails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class HospExRelServiceImpl implements  HospExRelService{

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;


    private final HospExRelSqlMapper hospExRelSqlMapper;

//    @Override
//    public List<HospPtDto> getWaitingPTList() {
//        return hospExRelSqlMapper.selectWaitingHospPTList();
//    }

    @Override
    public List<HospPtWithStudentDto> getWaitingAndTreatHospPtStudentList() {
        return hospExRelSqlMapper.selectWaitingAndTreatHospPTStudentList();
    }


    @Override
    public void enterReservation(HospResDto dto) {
        hospExRelSqlMapper.updateEnter(dto);
    }

    @Override
    public List<HospPtDetailDto> getPersonalChart(int stdId) {
        return hospExRelSqlMapper.selectPersonalChart(stdId);
    }

    @Override
    public List<HospPtDetailDto> getPersonalSequence(String dateString) {
        LocalDate date = LocalDate.parse(dateString);
        return hospExRelSqlMapper.selectPersonalSequence(date);
    }

    @Override
    public List<HospResWithStudentDto> getReservationList(String dateString) {
        LocalDate date = LocalDate.parse(dateString);
        return hospExRelSqlMapper.selectReservationList(date);
    }

    @Override
    public List<HospRegWithStudentDto> getRegisterList(String dateString) {
        LocalDate date = LocalDate.parse(dateString);
        return hospExRelSqlMapper.selectRegisterList(date);
    }

    @Override
    public void registerPatient(HospRegRequestDto hospRegRequestDto) {
        StudentDto studentDto = new StudentDto();
        studentDto.setName(hospRegRequestDto.getName());
        studentDto.setStudentNo(hospRegRequestDto.getStudentNo());

        studentDto = hospExRelSqlMapper.selectStudentDtoByNameStdNo(studentDto);

        if (studentDto == null) {
            throw new NullPointerException("학번, 이름이 틀렸습니다.");
        } else {
            registerHospRegByHospRegRequest(hospRegRequestDto, studentDto);

            registerHospPtByHospRegRequest(hospRegRequestDto, studentDto);
        }
    }

    private void registerHospPtByHospRegRequest(HospRegRequestDto hospRegRequestDto, StudentDto studentDto) {
        HospPtDto hospPtDto = new HospPtDto();
        hospPtDto.setDocId(hospRegRequestDto.getDocId());
        hospPtDto.setStdId(studentDto.getId());
        hospPtDto.setEnter(false);
        hospPtDto.setEr(hospRegRequestDto.isEr());
        hospPtDto.setTemp(hospRegRequestDto.getTemp());
        hospPtDto.setComment(hospRegRequestDto.getComment());

        hospExRelSqlMapper.insertStudentHospPt(hospPtDto);
    }

    private void registerHospRegByHospRegRequest(HospRegRequestDto hospRegRequestDto, StudentDto studentDto) {
        HospRegDto hospRegDto = new HospRegDto();
        hospRegDto.setDocId(hospRegRequestDto.getDocId());
        hospRegDto.setComment(hospRegRequestDto.getComment());
        hospRegDto.setStdId(studentDto.getId());

        hospExRelSqlMapper.insertStudentHospReg(hospRegDto);
    }

    @Override
    public void enteringPt(int ptId) {
        hospExRelSqlMapper.updatePtEntering(ptId);
    }

    @Override
    public void waitingPt(int ptId) {
        hospExRelSqlMapper.updatePtWaiting(ptId);
    }

    @Override
    public void printRx(HospRxDto hospRxDto) {
        System.out.println("hospRxDto = " + hospRxDto);
        hospExRelSqlMapper.updateRxPrint(hospRxDto);
    }

    @Override
    public List<HospDiseaseDto> getDiseaseList() {
        return hospExRelSqlMapper.selectDiseaseList();
    }

    @Override
    public List<HospMedicineDto> getMedicineList() {
        return hospExRelSqlMapper.selectMedicineList();
    }

    @Override
    public void reservationToPt(HospPtRequestDto hospPtRequestDto) {
        hospExRelSqlMapper.insertPtByReservation(hospPtRequestDto);
    }

    @Override
    public List<HospResTimeDto> registerReservationDateTime(List<HospResTimeDto> list) {
        List<HospResTimeDto> failed = new ArrayList<>();

        for (HospResTimeDto dto : list) {
            boolean exists = hospExRelSqlMapper.checkReservationExists(dto);
            if (!exists) {
                hospExRelSqlMapper.insertReservationDateTime(dto);
            } else {
                failed.add(dto); // 중복 발생한 항목
            }
        }

        return failed; // 실패한 항목만 반환
    }

    @Override
    public void cancelReservationTimes(List<HospResTimeDto> dtoList) {
        for (HospResTimeDto dto : dtoList) {
            hospExRelSqlMapper.deleteReservationTime(dto);
        }
    }

    @Override
    public void cancelReservationById(int id) {
        hospExRelSqlMapper.deleteReservationById(id);
    }

    @Override
    public List<HospResTimeDto> getReservationDateTime(String date) {
        return hospExRelSqlMapper.selectReservationDateTime(date);
    }

    @Override
    public StudentDto getSearchStudent(String str) {
        return hospExRelSqlMapper.selectForSearch(str);
    }

    @Override
    public void postChart(List<HospDiseaseDto> hospDiseaseDtoList, List<HospRxMeRequestDto> hospRxMeRequestDtoList, HospChartRequestDto hospChartRequestDto, List<MultipartFile> multipartFileList) {
        hospExRelSqlMapper.insertChart(hospChartRequestDto);

        // 2) 생성된 차트 ID
        int dxId = hospChartRequestDto.getId();

        // 3) 질병 목록: null 체크 후 스트림으로 dxId 세팅 및 insert
        if (hospDiseaseDtoList != null && !hospDiseaseDtoList.isEmpty()) {
            for (HospDiseaseDto hospDiseaseDto : hospDiseaseDtoList) {
                HospDxDisDto hospDxDisDto = new HospDxDisDto();
                hospDxDisDto.setDxId(dxId);
                hospDxDisDto.setDisId(hospDiseaseDto.getId());

                hospExRelSqlMapper.insertDxDis(hospDxDisDto);

            }
        }

        HospRxDto hospRxDto = new HospRxDto();
        hospRxDto.setDxId(dxId);
        hospRxDto.setExpiry(3);
        hospExRelSqlMapper.insertRx(hospRxDto);

        HospReceiptDto hospReceiptDto = new HospReceiptDto();
        hospReceiptDto.setDxId(dxId);
        hospReceiptDto.setAmount(20000);
        hospExRelSqlMapper.insertReceipt(hospReceiptDto);

        // 4) 처방 목록: null 체크 후 스트림으로 dxId 세팅 및 insert
        if (hospRxMeRequestDtoList != null && !hospRxMeRequestDtoList.isEmpty()) {
            for (HospRxMeRequestDto hospRxMeRequestDto : hospRxMeRequestDtoList) {
                HospRxMeDto hospRxMeDto = new HospRxMeDto();
                hospRxMeDto.setMedId(hospRxMeRequestDto.getId());
                hospRxMeDto.setRxId(hospRxDto.getId());
                hospRxMeDto.setCount(hospRxMeRequestDto.getCount());
                hospRxMeDto.setDuration(hospRxMeRequestDto.getDuration());
                hospRxMeDto.setFrequency(hospRxMeRequestDto.getFrequency());

                hospExRelSqlMapper.insertRxMe(hospRxMeDto);
            }
        }

        // 5) 사진 파일: null 체크 후 처리
        if (multipartFileList != null && !multipartFileList.isEmpty()) {
            for (MultipartFile multipartFile : multipartFileList) {
                String path = null;
                try {
                    path = makePhotoLocation(multipartFile.getBytes(), multipartFile.getOriginalFilename(), String.valueOf(dxId));
                } catch (IOException e) {
                    e.fillInStackTrace();
                }
                HospDxImgDto hospDxImgDto = new HospDxImgDto();
                hospDxImgDto.setPath(path);
                hospDxImgDto.setDxId(dxId);
                hospDxImgDto.setName(multipartFile.getOriginalFilename());

                hospExRelSqlMapper.insertImg(hospDxImgDto);
            }
        }

    }


    // 증명사진 경로 설정
    private String makePhotoLocation(byte[] buffer, String originalFilename, String id) {

        String fileDirPathString = fileRootPath + "/hosp/" + id + "/";

        File fileDirPath = new File(fileDirPathString);
        if (!fileDirPath.exists()) {
            fileDirPath.mkdirs();
        }

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd");
        String fileNameByDate = simpleDateFormat.format(new Date());

        String uuid = UUID.randomUUID().toString();
        long currentTime = System.currentTimeMillis();
        String fileNameByUUIDAndTime = uuid + "_" + currentTime;

        String fileName = fileNameByDate + "_" + fileNameByUUIDAndTime;
        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        fileName += ext;
        fileName = "/hosp/" + id + "/" + fileName;

        ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer);
        try {
            Thumbnails.of(inputStream).scale(1.0)
                    .toFile(fileDirPathString + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return fileName;
    }
}

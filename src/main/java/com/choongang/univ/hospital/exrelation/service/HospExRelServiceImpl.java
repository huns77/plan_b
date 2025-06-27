package com.choongang.univ.hospital.exrelation.service;

import com.choongang.univ.hospital.dto.*;
import com.choongang.univ.hospital.exrelation.mapper.HospExRelSqlMapper;
import com.choongang.univ.portal.dto.StudentDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class HospExRelServiceImpl implements  HospExRelService{

    private final HospExRelSqlMapper hospExRelSqlMapper;

//    @Override
//    public List<HospPtDto> getWaitingPTList() {
//        return hospExRelSqlMapper.selectWaitingHospPTList();
//    }

    @Override
    public List<HospPtWithStudentDto> getWaitingAndTreatHospPtStudentList() {
        return hospExRelSqlMapper.selectWaitingAndTreatHospPTStudentList();
    }

//    @Override
//    public List<HospPtWithStudentDto> getWaitingHospPtStudentList() {
//        return hospExRelSqlMapper.selectWaitingHospPTStudentList();
//    }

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

            }
        }

        // 4) 처방 목록: null 체크 후 스트림으로 dxId 세팅 및 insert
        if (hospRxMeRequestDtoList != null && !hospRxMeRequestDtoList.isEmpty()) {

        }

        // 5) 사진 파일: null 체크 후 처리
        if (multipartFileList != null && !multipartFileList.isEmpty()) {
        }

    }
}

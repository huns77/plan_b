package com.choongang.univ.hospital.exrelation.service;

import com.choongang.univ.hospital.dto.*;
import com.choongang.univ.portal.dto.StudentDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface HospExRelService {
//    List<HospPtDto> getWaitingPTList();
    List<HospPtWithStudentDto> getWaitingAndTreatHospPtStudentList();

//    List<HospPtWithStudentDto> getWaitingHospPtStudentList();

    List<HospPtDetailDto> getPersonalChart(int stdId);

    List<HospPtDetailDto> getPersonalSequence(String dateString);

    List<HospResWithStudentDto> getReservationList(String dateString);
    List<HospRegWithStudentDto> getRegisterList(String dateString);

    void registerPatient(HospRegRequestDto hospRegRequestDto);

    void enteringPt(int ptId);
    void waitingPt(int ptId);
    void printRx(HospRxDto hospRxDto);

    List<HospDiseaseDto> getDiseaseList();
    List<HospMedicineDto> getMedicineList();

    void reservationToPt(HospPtRequestDto hospPtRequestDto);

    void postChart(List<HospDiseaseDto> hospDiseaseDtoList,
                   List<HospRxMeRequestDto> hospRxMeRequestDtoList,
                   HospChartRequestDto hospChartRequestDto,
                   List<MultipartFile> multipartFileList);

    List<HospResTimeDto> registerReservationDateTime(List<HospResTimeDto> list);

    List<HospResTimeDto> getReservationDateTime(String date);
    void cancelReservationTimes(List<HospResTimeDto> dtoList);

    void cancelReservationById(int id);
    void enterReservation(HospResDto dto);

    StudentDto getSearchStudent(String str);
}

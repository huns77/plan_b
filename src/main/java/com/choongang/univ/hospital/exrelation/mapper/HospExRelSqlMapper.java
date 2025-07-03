package com.choongang.univ.hospital.exrelation.mapper;

import com.choongang.univ.hospital.dto.*;
import com.choongang.univ.portal.dto.StudentDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface HospExRelSqlMapper {

    List<HospPtDto> selectWaitingHospPTList();

//    List<HospPtWithStudentDto> selectWaitingHospPTStudentList();
    List<HospPtWithStudentDto> selectWaitingAndTreatHospPTStudentList();

//    HospStdDetailDto selectStdDetailDtoResChartList(
//            @Param("stdId") int stdId);
//
//    HospStdDetailDto selectStdDetailDtoRegChartList(
//            @Param("stdId") int stdId);

    List<HospPtDetailDto> selectPersonalChart(@Param("stdId") int stdId);

    List<HospPtDetailDto> selectPersonalSequence(@Param("date") LocalDate date);
    List<HospResWithStudentDto> selectReservationList(@Param("date") LocalDate date);
    List<HospRegWithStudentDto> selectRegisterList(@Param("date") LocalDate date);

    StudentDto selectStudentDtoByNameStdNo(StudentDto studentDto);
    void insertStudentHospReg(HospRegDto hospRegDto);
    void insertStudentHospPt(HospPtDto hospPtDto);

    void updatePtEntering(@Param("ptId") int ptId);
    void updatePtWaiting(@Param("ptId") int ptId);
    void updateRxPrint(HospRxDto hospRxDto);

    List<HospDiseaseDto> selectDiseaseList();
    List<HospMedicineDto> selectMedicineList();

    void insertPtByReservation(HospPtRequestDto hospPtRequestDto);

    void insertChart(HospChartRequestDto hospChartRequestDto);

    void insertRx(HospRxDto hospRxDto);
    void insertReceipt(HospReceiptDto hospReceiptDto);

    void insertDxDis(HospDxDisDto hospDxDisDto);

    void insertRxMe(HospRxMeDto hospRxMeDto);

    void insertImg(HospDxImgDto hospDxImgDto);

    void insertReservationDateTime(HospResTimeDto hospResTimeDto);
    void deleteReservationTime(HospResTimeDto hospResTimeDto);

    boolean checkReservationExists(HospResTimeDto hospResTimeDto);

    List<HospResTimeDto> selectReservationDateTime(String date);


    void deleteReservationById(int id);

    void insertPayment(HospPaymentDto paymentDto);

    void updateEnter(HospResDto hospResDto);

    StudentDto selectForSearch(@Param("str") String str);
}

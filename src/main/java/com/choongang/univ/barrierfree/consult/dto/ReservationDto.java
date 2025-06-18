package com.choongang.univ.barrierfree.consult.dto;

import lombok.Data;

@Data
public class ReservationDto {
    private int id;
    private int registerDisabilityStudentId;
    private int scheduleId;
    private int reservationStatusId;
}

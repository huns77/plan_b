package com.choongang.univ.job.reserve.dto;

import lombok.Data;

@Data
public class JobRoom {

    private int id;
    private int buildingId;
    private String name;
    private int capacity;
    private String img;
    private String floor;
    private String type;

}

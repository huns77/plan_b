package com.choongang.univ.barrierfree.rental.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BfRentalEquipmentDto {
    private int equipmentId;
    private int categoryId;
    private String photo;
    private String remark;
    private String status;
    private String factory;
    private LocalDateTime purchaseDate;
    private String size;
    private String weight;
    private String color;
    private Boolean requiresPower;
    private Boolean hasCable;
    private Boolean needsReset;
    private Boolean needsInternet;
    private String accessory;
    private String features;
    private String barcodeNumber;
    private String countryOfOrigin;
    private String owningDepartment;
}
 
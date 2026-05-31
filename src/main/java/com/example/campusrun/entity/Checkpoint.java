package com.example.campusrun.entity;

import lombok.Data;

@Data
public class Checkpoint {
    private Integer id;
    private String name;
    private String locationDesc;
    private Integer order;
    private Double lng;
    private Double lat;
}
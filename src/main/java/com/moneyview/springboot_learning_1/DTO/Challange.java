package com.moneyview.springboot_learning_1.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Challange {
    private Long id;
    @JsonProperty("currentMonth")
    private String month;
    private String description;

    public Challange(Long id, String month, String description){
        this.id = id;
        this.month = month;
        this.description = description;
    }


    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getMonth() {
        return month;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

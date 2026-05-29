package com.indivaragroup.services.dto;

import java.time.LocalDate;

public class Film {
    private String actressName;
    private String avCode;
    private LocalDate releaseDate;
    private String category;
    private String subCategory;

    public Film(String actressName, String avCode, LocalDate releaseDate, String category, String subCategory) {
        this.actressName = actressName;
        this.avCode = avCode;
        this.releaseDate = releaseDate;
        this.category = category;
        this.subCategory = subCategory;
    }

    public String getActressName() {
        return actressName;
    }

    public String getAvCode() {
        return avCode;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public String getCategory() {
        return category;
    }

    public String getSubCategory() {
        return subCategory;
    }
}

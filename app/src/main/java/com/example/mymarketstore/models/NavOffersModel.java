package com.example.mymarketstore.models;

public class NavOffersModel {

    String img_url;
    String type;

    public NavOffersModel() {
    }

    public NavOffersModel( String img_url, String type) {

        this.img_url = img_url;
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getImg_url() {
        return img_url;
    }

    public void setImg_url(String img_url) {
        this.img_url = img_url;
    }
}

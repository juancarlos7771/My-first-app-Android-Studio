package com.example.mymarketstore.models;

public class UserModel {
    String edtNameUser;
    String edtApellidoPaternoU;
    String edtApellidoMaternoU;
    String edtDni;
    String edtTelefonoU;
    String edtDireccionU;
    String edtPasswordUser;
    String edtEmailUser;
    String profileImg;

    public UserModel() {
    }

    public UserModel(String edtNameUser, String edtApellidoPaternoU, String edtApellidoMaternoU, String edtDni, String edtTelefonoU, String edtDireccionU, String edtPasswordUser, String edtEmailUser) {
        this.edtNameUser = edtNameUser;
        this.edtApellidoPaternoU = edtApellidoPaternoU;
        this.edtApellidoMaternoU = edtApellidoMaternoU;
        this.edtDni = edtDni;
        this.edtTelefonoU = edtTelefonoU;
        this.edtDireccionU = edtDireccionU;
        this.edtPasswordUser = edtPasswordUser;
        this.edtEmailUser = edtEmailUser;
    }

    public String getProfileImg() {
        return profileImg;
    }

    public void setProfileImg(String profileImg) {
        this.profileImg = profileImg;
    }

    public String getEdtNameUser() {
        return edtNameUser;
    }

    public void setEdtNameUser(String edtNameUser) {
        this.edtNameUser = edtNameUser;
    }

    public String getEdtApellidoPaternoU() {
        return edtApellidoPaternoU;
    }

    public void setEdtApellidoPaternoU(String edtApellidoPaternoU) {
        this.edtApellidoPaternoU = edtApellidoPaternoU;
    }

    public String getEdtApellidoMaternoU() {
        return edtApellidoMaternoU;
    }

    public void setEdtApellidoMaternoU(String edtApellidoMaternoU) {
        this.edtApellidoMaternoU = edtApellidoMaternoU;
    }

    public String getEdtDni() {
        return edtDni;
    }

    public void setEdtDni(String edtDni) {
        this.edtDni = edtDni;
    }

    public String getEdtTelefonoU() {
        return edtTelefonoU;
    }

    public void setEdtTelefonoU(String edtTelefonoU) {
        this.edtTelefonoU = edtTelefonoU;
    }

    public String getEdtDireccionU() {
        return edtDireccionU;
    }

    public void setEdtDireccionU(String edtDireccionU) {
        this.edtDireccionU = edtDireccionU;
    }

    public String getEdtPasswordUser() {
        return edtPasswordUser;
    }

    public void setEdtPasswordUser(String edtPasswordUser) {
        this.edtPasswordUser = edtPasswordUser;
    }

    public String getEdtEmailUser() {
        return edtEmailUser;
    }

    public void setEdtEmailUser(String edtEmailUser) {
        this.edtEmailUser = edtEmailUser;
    }
}

package com.example.mymarketstore.models;

import android.widget.EditText;

public class AdminModel {
    String aAdmin;
    String aPaternoA;
    String aMaternoA;
    String aDniA;
    String aTelefonoA;
    String aDireccionA;
    String aPasswordAdmin;
    String aEmailAdmin;

    public AdminModel() {
    }

    public AdminModel(String aAdmin, String aPaternoA, String aMaternoA, String aDniA, String aTelefonoA, String aDireccionA, String aPasswordAdmin, String aEmailAdmin) {
        this.aAdmin = aAdmin;
        this.aPaternoA = aPaternoA;
        this.aMaternoA = aMaternoA;
        this.aDniA = aDniA;
        this.aTelefonoA = aTelefonoA;
        this.aDireccionA = aDireccionA;
        this.aPasswordAdmin = aPasswordAdmin;
        this.aEmailAdmin = aEmailAdmin;
    }

    public String getaAdmin() {
        return aAdmin;
    }

    public void setaAdmin(String aAdmin) {
        this.aAdmin = aAdmin;
    }

    public String getaPaternoA() {
        return aPaternoA;
    }

    public void setaPaternoA(String aPaternoA) {
        this.aPaternoA = aPaternoA;
    }

    public String getaMaternoA() {
        return aMaternoA;
    }

    public void setaMaternoA(String aMaternoA) {
        this.aMaternoA = aMaternoA;
    }

    public String getaDniA() {
        return aDniA;
    }

    public void setaDniA(String aDniA) {
        this.aDniA = aDniA;
    }

    public String getaTelefonoA() {
        return aTelefonoA;
    }

    public void setaTelefonoA(String aTelefonoA) {
        this.aTelefonoA = aTelefonoA;
    }

    public String getaDireccionA() {
        return aDireccionA;
    }

    public void setaDireccionA(String aDireccionA) {
        this.aDireccionA = aDireccionA;
    }

    public String getaPasswordAdmin() {
        return aPasswordAdmin;
    }

    public void setaPasswordAdmin(String aPasswordAdmin) {
        this.aPasswordAdmin = aPasswordAdmin;
    }

    public String getaEmailAdmin() {
        return aEmailAdmin;
    }

    public void setaEmailAdmin(String aEmailAdmin) {
        this.aEmailAdmin = aEmailAdmin;
    }
}

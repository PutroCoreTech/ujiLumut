package com.example.ujilumut.data;

public class todos {

    public String iD,userID,title,status;

    public todos() {
    }

    public todos(String iD, String userID, String title, String status) {
        this.iD = iD;
        this.userID = userID;
        this.title = title;
        this.status = status;
    }

    public String getiD() {
        return iD;
    }

    public void setiD(String iD) {
        this.iD = iD;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

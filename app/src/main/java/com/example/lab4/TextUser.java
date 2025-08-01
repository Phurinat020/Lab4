package com.example.lab4;

public class TextUser extends User{
    //Attribute
    private String textName;
    //getter method
    public String getTextName() {
        return nameUser;
    }
    //setter method
    public void setTextName(String newNameUser) {
        this.textName = newNameUser;
    }
    //Method
    public String getSummary(){
        return nameUser+":("+userId+")";
    }
}

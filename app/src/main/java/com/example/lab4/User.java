package com.example.lab4;

public abstract class User {
    //Attribute
    String nameUser;
    int userId;
    //getter method
    public String getNameUser(){
        return nameUser;
    }
    public int getIdUser(){
        return userId;
    }
    //setter method
    public void setNameUser(String inputName){
        this.nameUser = inputName;
    }
    public void setIdUser(int inputId){
        this.userId = inputId;
    }
    //Method
    abstract public String getSummary();
    //System.out.println(name+":"+id":");
}

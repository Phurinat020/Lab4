package com.example.lab4;

public abstract class Note {
    //Attribute
    protected String title;
    protected String createdDate;

    //getter method
    public String getTitle(){
        return title;
    }
    public String getCreatedDate(){
        return createdDate;
    }

    //setter method
    public void setTitle(String inputTitle){
        this.title = inputTitle;
    }
    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    //method
    abstract void display();
        /*System.out.println(title);
        System.out.println(content);
        System.out.println(createdDate);*/

}

package com.example.lab4;

public class TextNote extends Note{
    //Attribute
    private String textContent;

    //setter method
    public void setTextContent(String inputText){
        this.textContent = inputText;
    }

    //getter method
    public String getTextContent(){
        return textContent;
    }
    //method
    @Override
    void display() {
        System.out.println(title);
        System.out.println(textContent);
        System.out.println(createdDate);
    }
}

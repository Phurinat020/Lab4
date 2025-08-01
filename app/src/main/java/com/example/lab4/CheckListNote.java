package com.example.lab4;

import java.util.List;

public class CheckListNote extends Note{
    //Attribute
    private List<String> itemList;

    //getter method
    public List<String> getItemList() {
        return itemList;
    }

    //setter method
    public void setItemList(List<String> itemList) {
        this.itemList = itemList;
    }

    //method
    @Override
    void display() {
        System.out.println(title + ":");
        System.out.println(itemList);
        System.out.println("Date : " + createdDate);
    }
}

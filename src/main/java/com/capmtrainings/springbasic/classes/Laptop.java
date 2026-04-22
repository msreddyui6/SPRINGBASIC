package com.capmtrainings.springbasic.classes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
// bean nothing but a class
public class Laptop {
    // class attributes
private Integer length;
private Integer width;
private String brandName;
@Autowired
private IHardDisk hardDisk;

// creating a constructor
public Laptop() {
    //IHardDisk hardDisk = new sonyHDD();
    //this.hardDisk = hardDisk;
    // tight coupling + we ourself managing the object of the dependency
    //this.hardDisk = new sonyHDD();
    System.out.println("Laptop Object was created successfully");
}

@Override
public String toString() {
    return "Laptop [length=" + length + ", width=" + width + ", brandName=" + brandName + "]";
}

public void bootLaptop() {
    System.out.println("Laptop is booting");
    this.hardDisk.startHDD();
    System.out.println("Laptop started with brand name " + brandName);
    this.hardDisk.readHDD();
}

public Integer getLength() {
    return length;
}
public void setLength(Integer length) {
    this.length = length;
}
public Integer getWidth() {
    return width;
}
public void setWidth(Integer width) {
    this.width = width;
}
public String getBrandName() {
    return brandName;
}
public void setBrandName(String brandName) {
    this.brandName = brandName;
}

}



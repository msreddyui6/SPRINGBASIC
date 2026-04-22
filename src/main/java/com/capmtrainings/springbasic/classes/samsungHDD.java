package com.capmtrainings.springbasic.classes;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
//@Primary
@Component
public class samsungHDD implements IHardDisk {

    @Override
    public void startHDD() {
        System.out.println("Samsung HDD is starting");
    }

    @Override
    public void readHDD() {
        System.out.println("Samsung HDD is reading data @speed of 200MB/s");
    }

}

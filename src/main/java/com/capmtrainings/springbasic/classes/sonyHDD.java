package com.capmtrainings.springbasic.classes;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
//@Primary
@Component
public class sonyHDD implements IHardDisk {

    @Override
    public void startHDD() {
        System.out.println("Sony HDD is starting");
    }

    @Override
    public void readHDD() {
        System.out.println("Sony HDD is reading data @speed of 100MB/s");
    }

}

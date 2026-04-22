package com.capmtrainings.springbasic.classes;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
@Primary
@Component
public class scanDiskHDD  implements IHardDisk {

    @Override
    public void startHDD() {
        System.out.println("ScanDisk HDD is starting");
    }

    @Override
    public void readHDD() {
        System.out.println("ScanDisk HDD is reading data @speed of 150MB/s");
    }

}

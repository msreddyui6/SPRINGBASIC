package com.capmtrainings.springbasic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.capmtrainings.springbasic.classes.Laptop;

@SpringBootApplication
public class SpringbasicApplication {

	public static void main(String[] args) {
		// get the memory object of spring in whcich all the objects will lie
		ConfigurableApplicationContext context = SpringApplication.run(SpringbasicApplication.class, args);
		// we will ask springframework to create our object
		Laptop appleA8 = context.getBean(Laptop.class);
		appleA8.setBrandName("Apple");
		appleA8.setLength(100);
		appleA8.setWidth(150);
		appleA8.bootLaptop();

		System.out.println(appleA8.toString());

		Laptop lenovoL480 = context.getBean(Laptop.class);
		lenovoL480.setBrandName("Lenovo");
		lenovoL480.setLength(200);
		lenovoL480.setWidth(250);
		lenovoL480.bootLaptop();
		System.out.println(lenovoL480.toString());

		// self manging the  object yourself
		//Laptop appleA8 = new Laptop();
	}

}

package com.angycorp.cocoon;

import org.springframework.boot.SpringApplication;

public class TestCocoonApplication {

	public static void main(String[] args) {
		SpringApplication.from(CocoonApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

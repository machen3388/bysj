package com.example.PictureAndVideoSharingSystem;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.PictureAndVideoSharingSystem.Mapper")
public class PictureAndVideoSharingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(PictureAndVideoSharingSystemApplication.class, args);
	}

}

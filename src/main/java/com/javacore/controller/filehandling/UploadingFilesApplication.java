package com.javacore.controller.filehandling;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.Bean;

import com.javacore.uploadingfiles.storage.StorageService;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UploadingFilesApplication {
    // public static void main(String[] args) {
	// 	SpringApplication.run(UploadingFilesApplication.class, args);
	// }

	@Bean
	CommandLineRunner init(StorageService storageService) {
		return (args) -> {
			storageService.deleteAll();
			storageService.init();
		};
	}
    
}

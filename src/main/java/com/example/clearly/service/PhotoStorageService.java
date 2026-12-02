package com.example.clearly.service;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PhotoStorageService {

	
	//photos will be saved in uploads folder
	private final  Path uploadDir = Paths.get("Uploads").toAbsolutePath();
	
	public String Store(MultipartFile file)
	{
		if(!List.of("image/jpeg" , "image/png").contains(file.getContentType()))
		{
			//method from invalidPhotoException
			throw new InvalidPhotoException("Photos must be JPEG or PNG images.");
		}
		
		//give it a random name and save it into uploads
		String storedName = UUID.randomUUID().toString();
		
		try {
			Files.createDirectories(uploadDir);
			file.transferTo(uploadDir.resolve(storedName));
		} catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return storedName;
		
		
	}
	
	// gets a saved photo back
    public Resource load(String storedName) {
        return new FileSystemResource(uploadDir.resolve(storedName));
    }
	
	
	
	
	
}

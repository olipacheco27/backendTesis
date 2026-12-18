package com.swapspot.user.infrastructure.adapter.externalservices.interfaces;

import org.springframework.web.multipart.MultipartFile;

public interface StorageService {
    public String uploadImage(MultipartFile file);
}

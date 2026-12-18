package com.swapspot.user.application.usecases;

import com.swapspot.user.domain.model.dto.ProfileDto;
import com.swapspot.user.domain.model.dto.UserDto;
import com.swapspot.user.domain.model.dto.request.InterestCategoryUpdateRequest;
import com.swapspot.user.domain.model.dto.request.UsuarioCreationRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface UserGenericUC {
    UserDto create(UsuarioCreationRequest request, String userUID, String userEmail);

    UserDto getById(String id);
    List<UserDto> getAll();
    void deleteById(String id);
    UserDto update(UsuarioCreationRequest request, Long id);
    boolean existsByUsername(String username);
    UserDto updateUserInterests(String user_id, InterestCategoryUpdateRequest interestCategoryUpdateRequest);
    String updateUserPfp(MultipartFile file, String user_uid);

    void verifyUsersEmail(String oobCode, String apiKey);
}

package com.swapspot.user.domain.model.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UsuarioCreationRequest {
    private String password;
    private Boolean emailVerified;
    private String username;
    private ProfileRequest profile;
}

package com.swapspot.user.infrastructure.rest.controller;

import com.google.firebase.auth.FirebaseAuth;
import com.swapspot.user.application.service.UserGenService;
import com.swapspot.user.application.usecases.UserGenericUC;
import com.swapspot.user.domain.model.dto.ProfileDto;
import com.swapspot.user.domain.model.dto.RoleDto;
import com.swapspot.user.domain.model.dto.UserDto;
import com.swapspot.user.domain.model.dto.request.InterestCategoryUpdateRequest;
import com.swapspot.user.domain.model.dto.request.UsuarioCreationRequest;
import com.swapspot.user.infrastructure.adapter.exception.UserNotFoundException;
import com.swapspot.user.infrastructure.config.AllowedRoles;
import com.swapspot.user.utils.Validator;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserGenericUC userGenService;

    public UserController(UserGenService userGenService) {
        this.userGenService = userGenService;
    }

    @AllowedRoles({"ADMIN"})
    @GetMapping
    public ResponseEntity<List<UserDto>> getAll() {
        return ResponseEntity.ok(userGenService.getAll());
    }

    // @AllowedRoles({"ADMIN", "COLECCIONISTA BASE"})
    @PostMapping()
    public ResponseEntity<UserDto> create(@RequestBody UsuarioCreationRequest usuarioCreationRequest,
                                          @RequestHeader("X-User-UUID") String fbUID,
                                          @RequestHeader(value = "X-User-Email", required = false) String email,
                                          @RequestHeader(value = "X-User-Email-Verified") String emailVerified) {

        // Si ya existe, inicio sesión (devuelvo cookie)
        UserDto existingUser = userGenService.getById(fbUID);
        if (existingUser != null) {
            return ResponseEntity.ok(existingUser); // 200 OK
        }

        usuarioCreationRequest.setEmailVerified(Boolean.getBoolean(emailVerified));
        UserDto newUser = userGenService.create(usuarioCreationRequest, fbUID, email);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser); // 201 Created
    }

    @AllowedRoles({"ADMIN", "COLECCIONISTA BASE"})
    @DeleteMapping("/{user_id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("user_id") String user_id) {
        userGenService.deleteById(user_id);
    }


    /*
    *
    *
    *     PUEDE SER UN /ME CONSIDERAR
    *
    */
    @AllowedRoles({"ADMIN", "COLECCIONISTA BASE"})
    @GetMapping("/{user_id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable("user_id") String user_id,
                                               @RequestHeader("X-User-UUID") String fbUID) {

        // Validate user to be the same!
        Validator.validateUser(user_id, fbUID);

        // function
        UserDto user = userGenService.getById(user_id);
        if (user == null) {
            throw new UserNotFoundException("Usuario no encontrado");
        }
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{user_id}/role")
    public ResponseEntity<RoleDto> getUserRole(@PathVariable("user_id") String user_id) {

        UserDto existingUser = userGenService.getById(user_id);
        if (existingUser != null) {
            return ResponseEntity.ok(existingUser.getActiveRole()); // 200 OK
        }
        throw new UserNotFoundException("Usuario no encontrado"); // 404
    }

    @GetMapping("/username-check")
    public ResponseEntity<Map<String, String>> checkUserName(@RequestParam String username) {
        boolean exists = userGenService.existsByUsername(username);
        Map<String, String> response = new HashMap<>();
        if (exists) {
            response.put("error", "El usuario ya existe");
        } else {
            response.put("error", "");
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{user_id}/profile/interests")
    public ResponseEntity<Map<String, List<?>>> getInterestsPerUser(@PathVariable("user_id") String user_id,
                                                                    @RequestHeader("X-User-UUID") String fbUID) {
        // Validate user to be the same!
        Validator.validateUser(user_id, fbUID);

        // function
        UserDto existingUser = userGenService.getById(user_id);
        ProfileDto profile = existingUser.getProfile();
        Map<String, List<?>> response = new LinkedHashMap<>();
        response.put("categories", new ArrayList<>(profile.getCategories()));
        response.put("interests", new ArrayList<>(profile.getInterests()));

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{user_id}/profile/interests")
    public ResponseEntity<ProfileDto> putInterests(@PathVariable("user_id") String user_id,
                                                   @RequestHeader("X-User-UUID") String fbUID,
                                                   @RequestBody InterestCategoryUpdateRequest interestCategoryUpdateRequest) {
        // Validate user to be the same!
        Validator.validateUser(user_id, fbUID);

        // function
        UserDto userUPDATED = userGenService.updateUserInterests(user_id, interestCategoryUpdateRequest);

        return ResponseEntity.ok(userUPDATED.getProfile());
    }

    @PostMapping(value = "/{user_id}/profile/picture", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public  ResponseEntity<Map<String, String>> changeProfilePicture(@RequestPart("file") MultipartFile file,
                                                                     @RequestHeader("X-User-UUID") String fbUID,
                                                                     @PathVariable("user_id") String user_id){
        // Validate user to be the same!
        Validator.validateUser(user_id, fbUID);

        // function
        String imageUrl = userGenService.updateUserPfp(file, fbUID);

        // create response and return
        Map<String, String> response = new HashMap<>();
        response.put("pfp_url", imageUrl);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/signout")
    public ResponseEntity<?> endUserSesion(@RequestHeader("X-User-UUID") String fbUID){
        try {
            FirebaseAuth.getInstance().revokeRefreshTokens(fbUID);
            return ResponseEntity.ok(Map.of("status", "Sesión terminada correctamente"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al cerrar sesión", "msg", e.getMessage()));
        }
    }

    @GetMapping("/verify-email")
    public ResponseEntity<?> verifyUsersEmail(@RequestParam String oobCode,
                                              @RequestParam String apiKey) {
        userGenService.verifyUsersEmail(oobCode, apiKey);
        return ResponseEntity.ok("Ok");
    }
}

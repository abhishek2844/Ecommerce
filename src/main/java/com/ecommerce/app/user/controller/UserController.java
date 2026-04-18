package com.ecommerce.app.user.controller;


import com.ecommerce.app.common.api.ApiResponse;
import com.ecommerce.app.user.dto.LoginRequestDTO;
import com.ecommerce.app.user.dto.LoginResponseDTO;
import com.ecommerce.app.user.dto.UserRequestDTO;
import com.ecommerce.app.user.dto.UserResponseDTO;
import com.ecommerce.app.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponseDTO>> register(
            @Valid @RequestBody UserRequestDTO request) {

        UserResponseDTO response = userService.register(request);

        return ResponseEntity.ok(
                ApiResponse.<UserResponseDTO>builder()
                        .message("User registered successfully")
                        .data(response)
                        .build()
        );
    }

  /*  @PostMapping("/register")
    public UserResponseDTO register(@Valid @RequestBody UserRequestDTO request){
        return userService.register(request);
    }*/


    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponseDTO>> login(
            @Valid @RequestBody LoginRequestDTO request) {

        LoginResponseDTO response = userService.login(request);

        return ResponseEntity.ok(
                ApiResponse.<LoginResponseDTO>builder()
                        .message("Login successful")
                        .data(response)
                        .build()
        );
    }
/*    @PostMapping("/login")
    public LoginResponseDTO login(@Valid @RequestBody LoginRequestDTO request){
        return userService.login(request);
    }*/

    @GetMapping("/test")
    public ApiResponse<String> test() {
        return ApiResponse.<String>builder()
                .message("Success")
                .data("Protected API working")
                .build();
    }

/*    @GetMapping("/test")
    public String test(){
        return "Protected API working";
    }*/

    @GetMapping("/users/profile")
    public String userAPI(){
        return "User API accessed";
    }

    @GetMapping("/admin/dashboard")
    public String adminAPI(){
        return "Admin API accessed";
    }


}

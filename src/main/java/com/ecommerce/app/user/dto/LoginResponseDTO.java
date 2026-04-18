package com.ecommerce.app.user.dto;


import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginResponseDTO {


    private String email;
    private String message;
    private String token;

}

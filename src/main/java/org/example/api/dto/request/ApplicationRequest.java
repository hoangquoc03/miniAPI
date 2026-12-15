package com.example.recruitment.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplicationRequest {
    @NotBlank
    @Size(max = 255)
    private String candidateName;

    @NotBlank
    @Email
    @Size(max = 255)
    private String email;

    @Pattern(regexp = "^$|^[+]?[0-9 ()-]{7,32}$")
    @Size(max = 32)
    private String phone;

    @Size(max = 2048)
    private String cvUrl;

    private String coverLetter;
}

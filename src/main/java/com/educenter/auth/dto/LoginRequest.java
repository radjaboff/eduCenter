package com.educenter.auth.dto;

import jakarta.validation.constraints.NotBlank;

/** Login va parol. */
public record LoginRequest(


        @NotBlank(message = "Must not be blank")
        String username,

        @NotBlank(message = "Must not be blank")
        String password
) {

}

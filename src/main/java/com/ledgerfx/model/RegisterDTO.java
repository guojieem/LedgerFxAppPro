package com.ledgerfx.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterDTO extends LoginDTO {

    @NotBlank(message = "密码不能为空")
    private String confirmPassword;

}

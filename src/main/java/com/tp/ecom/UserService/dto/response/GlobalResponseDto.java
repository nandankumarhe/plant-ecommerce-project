package com.tp.ecom.UserService.dto.response;

import lombok.Data;

@Data
public class GlobalResponseDto {

    private String message;
    private boolean error;
    private Object data;

    public GlobalResponseDto(String message, boolean error, Object data) {
        this.message = message;
        this.error = error;
        this.data = data;
    }
}

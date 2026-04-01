package com.testing.demo.exception;

import java.time.LocalDateTime;

public class ErrorResponse { private String code;
    private String message;

    public ErrorResponse(String code, String message) {
        this.code = code;
        this.message = message;
    }


}

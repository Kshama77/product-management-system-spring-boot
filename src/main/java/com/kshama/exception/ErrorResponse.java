package com.kshama.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor

public class ErrorResponse {

    private LocalDateTime timestamp;

    private String message;

    private int statusCode;

}

package com.irrahub.duhd.mainapi.exception;


import java.time.Instant;

import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.server.ServerWebExchange;

import io.netty.handler.timeout.TimeoutException;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@ControllerAdvice  // ← Makes it global
public class GlobalExceptionHandler {

    // Handles custom NotFoundException
    @ExceptionHandler(NotFoundException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleNotFound(NotFoundException ex, ServerWebExchange exchange) {                
        return Mono.just(ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .contentType(MediaType.APPLICATION_JSON)
                .body(ErrorResponse.builder()
                        .message(ex.getMessage())
                        .timestamp(Instant.now())
                        .path(exchange.getRequest().getURI().toString())
                        .build()));
                //.body(new ErrorResponse(ex.getMessage(), Instant.now(), exchange.getRequest().getURI().toString())));
    }

    // Handles validation errors
    @ExceptionHandler(WebExchangeBindException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleValidation(WebExchangeBindException ex) {
        return Mono.just(ResponseEntity
                .badRequest()
                .contentType(MediaType.APPLICATION_JSON)
                .body(ErrorResponse.builder()
                        .message(ex.getMessage())
                        .timestamp(Instant.now())
                        .path(ex.getBindingResult().getObjectName())
                        .build()));
                        
    }

    @ExceptionHandler(TimeoutException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleTimeout(TimeoutException ex, ServerWebExchange exchange) {
        return Mono.just(ResponseEntity
                .status(HttpStatus.GATEWAY_TIMEOUT)
                .contentType(MediaType.APPLICATION_JSON)
                .body(ErrorResponse.builder()
                        .message(ex.getMessage())
                        .timestamp(Instant.now())
                        .path(exchange.getRequest().getURI().toString())
                        .build()));
    }

    @ExceptionHandler(Exception.class)
    public Mono<ResponseEntity<ErrorResponse>> handleGeneric(Exception ex, ServerWebExchange exchange) {
        log.error("Unhandled exception", ex);  // ← Logging
        return Mono.just(ResponseEntity
                .internalServerError()
                .contentType(MediaType.APPLICATION_JSON)
                .body(ErrorResponse.builder()
                        .message(ex.getMessage())
                        .timestamp(Instant.now())
                        .path(exchange.getRequest().getURI().toString())
                        .build()));
    }
}

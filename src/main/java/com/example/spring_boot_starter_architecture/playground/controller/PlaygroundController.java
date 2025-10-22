package com.example.spring_boot_starter_architecture.playground.controller;

import com.example.spring_boot_starter_architecture.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/playground")
public class PlaygroundController extends BaseController {

    private static final Logger logger = LoggerFactory.getLogger(PlaygroundController.class);

    @GetMapping("/success-message")
    public ResponseEntity<SuccessResponse<String>> getSuccessMessage() {
        logger.info("Success message api.");
        return success(SuccessMessage.PLAYGROUND_SUCCESS_MESSAGE);
    }

    @GetMapping("/success-data")
    public ResponseEntity<SuccessResponse<List<String>>> getSuccessData() {
        return success(List.of("Success response with data"), SuccessMessage.PLAYGROUND_SUCCESS_MESSAGE);
    }

    @GetMapping("/error")
    public ResponseEntity<ErrorResponse> getError() {
        return error(ErrorMessage.PLAYGROUND_ERROR_MESSAGE, HttpStatus.BAD_REQUEST, "/playground/error");
    }

    @GetMapping("/error-with-code")
    public ResponseEntity<ErrorResponse> getErrorWithCode() {
        return error(ErrorMessage.PLAYGROUND_ERROR_CODE_MESSAGE, HttpStatus.BAD_REQUEST, ErrorCode.PLAYGROUND_ERROR_CODE, "/playground/error-with-code");
    }
}

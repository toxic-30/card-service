package com.toxic30.card.exception;

import com.toxic30.card.dto.ErrorResponseDTO;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

        @Override
        protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                         HttpHeaders headers, HttpStatusCode status, WebRequest webRequest){
            Map<String, String> validationError = new HashMap<>();
            List<ObjectError> validationErrorList = ex.getBindingResult().getAllErrors();
            validationErrorList.forEach((error ->{
                String fieldName = error.getObjectName();
                String validationmsg = error.getDefaultMessage();
                validationError.put(fieldName,validationmsg);
            }));
            return new ResponseEntity<>(validationError, HttpStatus.BAD_REQUEST);
        }

        @ExceptionHandler(CardAlreadyExist.class)
        public ResponseEntity<ErrorResponseDTO> handleCardAlreadyExistException
                (CardAlreadyExist exception,WebRequest webRequest){

            ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                    webRequest.getDescription(false),
                    HttpStatus.BAD_REQUEST,
                    exception.getMessage(),
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
        @ExceptionHandler(ResourceNotFound.class)
        public ResponseEntity<ErrorResponseDTO> handleResourceNotFoundException
                (ResourceNotFound exception,WebRequest webRequest){

            ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                    webRequest.getDescription(false),
                    HttpStatus.BAD_REQUEST,
                    exception.getMessage(),
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
        @ExceptionHandler(Exception.class)
        public ResponseEntity<ErrorResponseDTO> handleGlobalException
                (CardAlreadyExist exception,WebRequest webRequest){
            ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                    webRequest.getDescription(false),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage(),
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(errorResponse,HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }



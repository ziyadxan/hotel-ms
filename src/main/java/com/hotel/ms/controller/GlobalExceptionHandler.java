package com.hotel.ms.controller;

import com.hotel.ms.exception.BookingNotFoundException;
import com.hotel.ms.exception.DuplicateRoomNumberException;
import com.hotel.ms.exception.GeneralExceptionResponse;
import com.hotel.ms.exception.InvalidBookingDateException;
import com.hotel.ms.exception.InvalidPersonSizeException;
import com.hotel.ms.exception.RoomAlreadyExistsException;
import com.hotel.ms.exception.RoomNotFoundException;
import com.hotel.ms.exception.RoomUnavailableException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RoomNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleRoomNotFoundException(RoomNotFoundException ex) {
        return new GeneralExceptionResponse(ex.getMessage(), "ROOM_NOT_FOUND");
    }

    @ExceptionHandler(InvalidPersonSizeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public GeneralExceptionResponse handleInvalidPersonSizeException(InvalidPersonSizeException ex) {
        return new GeneralExceptionResponse(ex.getMessage(), "INVALID_PERSON_RANGE");
    }

    @ExceptionHandler(RoomAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralExceptionResponse handleRoomAlreadyExistsException(RoomAlreadyExistsException ex) {
        return new GeneralExceptionResponse(ex.getMessage(), "ROOM_ALREADY_EXISTS");
    }

    @ExceptionHandler(DuplicateRoomNumberException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralExceptionResponse handleDuplicateRoomNumberException(DuplicateRoomNumberException ex) {
        return new GeneralExceptionResponse(ex.getMessage(), "DUPLICATE_ROOM_NUMBER");
    }

    @ExceptionHandler(BookingNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleBookingNotFoundException(BookingNotFoundException ex) {
        return new GeneralExceptionResponse(ex.getMessage(), "BOOKING_NOT_FOUND");
    }

    @ExceptionHandler(RoomUnavailableException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public GeneralExceptionResponse handleRoomUnavailableException(RoomUnavailableException ex) {
        return new GeneralExceptionResponse(ex.getMessage(), "ROOM_UNAVAILABLE");
    }

    @ExceptionHandler(InvalidBookingDateException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public GeneralExceptionResponse handleInvalidBookingDateException(InvalidBookingDateException ex) {
        return new GeneralExceptionResponse(ex.getMessage(), "INVALID_BOOKING_DATE");
    }
}
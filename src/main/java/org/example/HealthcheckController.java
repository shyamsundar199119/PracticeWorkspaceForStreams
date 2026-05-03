package org.example;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.ZonedDateTime;

@RestController
class HealthcheckController {

    // Your solution

    @GetMapping(value = "/healthcheck",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity healthcheck(@RequestParam FormatLevel format) {
        /*if(format==FormatLevel.short)
        return new ResponseEntity(HttpStatus.OK);
        else if(format==FormatLevel.full)
            return new ResponseEntity(HttpStatus.OK);*/

        return new ResponseEntity(HttpStatus.BAD_REQUEST);
    }

    @PutMapping(value = "/healthcheck",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity healthcheckPut() {
        return new ResponseEntity(HttpStatus.METHOD_NOT_ALLOWED);
    }

    @PostMapping(value = "/healthcheck",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity healthcheckPost() {
        return new ResponseEntity(HttpStatus.METHOD_NOT_ALLOWED);
    }


    @DeleteMapping(value = "/healthcheck",
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity healthcheckDelete() {
        return new ResponseEntity(HttpStatus.METHOD_NOT_ALLOWED);
    }



public enum FormatLevel{
    FULL("full") ,
    SHORT ("short");
    private final String label;
    private FormatLevel(String label){
        this.label=label;
    }
    }
}
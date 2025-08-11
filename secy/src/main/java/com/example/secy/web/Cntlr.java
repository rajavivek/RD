package com.example.secy.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Cntlr {

    @GetMapping(value = "/ui")
    ResponseEntity<?> asd(){
        return ResponseEntity.ok("Asd");
    }

    @GetMapping(value = "/ui2")
    ResponseEntity<?> asd2(){
        return ResponseEntity.ok("ui2");
    }
    @GetMapping(value = "/ui3")
    ResponseEntity<?> asd3(){
        return ResponseEntity.ok("ui3");
    }

}

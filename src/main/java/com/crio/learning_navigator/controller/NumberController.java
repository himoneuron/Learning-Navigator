package com.crio.learning_navigator.controller;

import com.crio.learning_navigator.services.NumberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/easter-egg")
public class NumberController {

    @Autowired
    private NumberService numberService;
    
    @GetMapping("/hidden-feature/{number}")
    public ResponseEntity<String> getRandomNumberFact(@PathVariable int number) {
        // The test expects a JSON response, but the service returns a plain string.
        // Let's format it as a JSON object to match the test case.
        String numberFact = numberService.getNumberFact(number);
        String jsonResponse = String.format("{\"message\": \"Great! You have found the hidden number fact \", \"response\": \"%s\"}", numberFact.replace("\"", "\\\""));
        return ResponseEntity.ok().body(jsonResponse);
}
}
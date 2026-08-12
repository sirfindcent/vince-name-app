package com.vince.backend.dto;

// Takes raw text and turn it into a standarized data transfer object so it looks clean when sent over the web
public class GreetingResponse {

    private final String greeting;

    public GreetingResponse(String greeting){
        this.greeting = greeting;
    }

    // Jackson needs this getter to extract the value and create the JSON!
    public String getGreeting(){
        return greeting;
    }


}

package com.gustavodscruz.controllers;


public class HelloController implements com.gustavodscruz.openapi.api.HelloApi {
    /**
     *
     *
     * @return Test endpoint.
     */
    @Override
    public com.gustavodscruz.openapi.model.HelloDto helloGet() {
        return com.gustavodscruz.openapi.model.HelloDto.builder()
                .message("Hello World!")
                .build();
    }
}

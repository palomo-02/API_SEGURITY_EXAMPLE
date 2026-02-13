package com.dwes.security.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/palomo")
public class RutaPersonalizada {
	private static final Logger logger = LoggerFactory.getLogger(AuthorizationController.class);
	

    @GetMapping
    public ResponseEntity<String> saludito() {
    	logger.info("## AuthorizationController :: sayHello" );
        return ResponseEntity.ok("Hola, esta es mi ruta personalizada");
    }
}
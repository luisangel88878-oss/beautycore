package com.sena.beautycore.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.beautycore.service.AdministradorService;

import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping("/api/administradores")
@RequiredArgsConstructor


public class AdministradorController {

    private final AdministradorService adminser;

    

}

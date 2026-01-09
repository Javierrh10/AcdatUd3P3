package com.javierrh10.empresa_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Esta clase ...
 *
 * @Autor: Javier Raposo Huelva
 * @Version: 2026:01
 */
@RestController
public class InfoController {

    @GetMapping("/informacion")
    public String info() {
        return "Hola mundo🤫👺💀";
    }
}

package com.mooi.service.security.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Validated
public class RoleController {
//✅ RoleController (/roles)
//    Encargado de CRUD de roles (Admin, Usuario, etc.).
//
//    Método	Ruta	Descripción
//    GET	/roles	Obtener todos los roles
//    GET	/roles/{id}	Obtener rol por ID
//    POST	/roles	Crear un nuevo rol
//    PUT	/roles/{id}	Actualizar un rol
//    DELETE	/roles/{id}	Eliminar un rol
}

package com.anthony.entity;

public record Client(
        Long id,
        String dni,
        String nombres,
        String apellidos,
        String usuario,
        String contrasenia,
        int port) {
}

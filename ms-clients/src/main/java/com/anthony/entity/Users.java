package com.anthony.entity;

import java.util.Date;

public record Users(
        Long id,
        String dni,
        String nombres,
        String apellidos,
        Date nacimiento,
        int port
) {
}

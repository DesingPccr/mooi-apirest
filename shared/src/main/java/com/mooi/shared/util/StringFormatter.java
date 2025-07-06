package com.mooi.shared.util;

import java.text.Normalizer;

public class StringFormatter {
    public static String formatearPermiso(String nombreMenu) {
        // Eliminar tildes y caracteres especiales
        String normalizado = Normalizer.normalize(nombreMenu, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");

        // Quitar espacios, convertir a mayúsculas y concatenar
//        String nombreMen = normalizado.replaceAll("\\s+", "").toUpperCase();
//        return nombreMen + "_" + permiso.toUpperCase();
        return normalizado;
    }

    public static String eliminarEspacios(String texto) {
        if (texto == null) {
            return null;
        }
        return texto.replaceAll("\\s+", "");
    }
}

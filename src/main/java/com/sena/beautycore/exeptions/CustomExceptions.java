package com.sena.beautycore.exeptions;

import java.util.Map;

import lombok.Getter;

//public final class	Impide que otra clase herede de CustomExceptions.
public final class CustomExceptions {

    // Constructor privado para evitar instanciación desde otras clases
    private CustomExceptions() {
    }

    public static class ReglaNegocioException
            extends RuntimeException {

        public ReglaNegocioException(String mensaje) {
            super(mensaje);
        }
    }

    // Excepción para solicitudes inválidas
    public static class SolicitudInvalidaException
            extends RuntimeException {

        public SolicitudInvalidaException(String mensaje) {
            super(mensaje);
        }
    }

    // Excepción para múltiples errores de validación
    @Getter
    public static class ValidacionMultipleException
            extends RuntimeException {

        private final Map<String, String> errores;

        public ValidacionMultipleException(
                Map<String, String> errores) {

            super("Se encontraron errores en los datos proporcionados");

            this.errores = Map.copyOf(errores);
        }
    }
}
package com.proarqui.util;

/**
 * @author Wilson
 */
public class EnumMapper {

    private EnumMapper() {
    }

    public static <T extends Enum<T>> T fromString(Class<T> enumClass, String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        try {
            return Enum.valueOf(enumClass, value.trim());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(
                "Valor '" + value + "' no válido para el enum " + enumClass.getSimpleName(), e
            );
        }
    }

    public static String toString(Enum<?> enumValue) {
        return enumValue != null ? enumValue.name() : null;
    }
}

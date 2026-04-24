package com.kauesantos.desafiopicpay.authorization;

public record Authorization(
        String message
) {

    public static final String AUTORIZADO = "Autorizado";

    public boolean isAuthorized() {
        return message.equals(AUTORIZADO);
    }
}

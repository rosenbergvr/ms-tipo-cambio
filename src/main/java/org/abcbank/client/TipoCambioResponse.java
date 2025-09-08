package org.abcbank.client;

public record TipoCambioResponse(
        String fecha,
        Double sunat,
        Double compra,
        Double venta
) {}

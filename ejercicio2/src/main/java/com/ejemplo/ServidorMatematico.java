package com.ejemplo;

import io.javalin.Javalin;

public class ServidorMatematico {

    public static void main(String[] args) {
        Javalin app = Javalin.create().start(8000);

        app.get("/suma/:a/:b", ctx -> {
            double a = Double.parseDouble(ctx.pathParam("a"));
            double b = Double.parseDouble(ctx.pathParam("b"));
            double resultado = a + b;
            ctx.result("Resultado de la suma: " + resultado);
        });
        app.get("/resta/:a/:b", ctx -> {
            double a = Double.parseDouble(ctx.pathParam("a"));
            double b = Double.parseDouble(ctx.pathParam("b"));
            double resultado = a - b;
            ctx.result("Resultado de la resta: " + resultado);
        });
        app.get("/multiplicacion/:a/:b", ctx -> {
            double a = Double.parseDouble(ctx.pathParam("a"));
            double b = Double.parseDouble(ctx.pathParam("b"));
            double resultado = a * b;
            ctx.result("Resultado de la multiplicación: " + resultado);
        });
    }
}

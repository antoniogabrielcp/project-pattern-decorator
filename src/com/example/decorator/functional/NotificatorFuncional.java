package com.example.decorator.functional;

import java.util.function.Consumer;

public class NotificatorFuncional {
    // Componente Base (Comportamento padrão)
    public static final Consumer<String> sendEmail = msg ->
            System.out.println("Sending e-mail with message: " + msg);

    // Decorador 1
    public static final Consumer<String> sendSMS = msg ->
            System.out.println("Sending SMS with message: " + msg);

    // Decorador 2
    public static final Consumer<String> sendWhatsApp = msg ->
            System.out.println("Sending WhatsApp with message: " + msg);
}

package com.example.decorator.heritage;

public final class NotificadorSMS extends NotificadorDecorator{
    public NotificadorSMS(Notificador notificador) {
        super(notificador);
    }

    @Override
    public void send(String message) {
        super.send(message); // Executa o comportamento anterior
        sendSMS(message);    // Adiciona o novo comportamento
    }

    private void sendSMS(String message) {
        System.out.println("Sending SMS with message: " + message);
    }
}

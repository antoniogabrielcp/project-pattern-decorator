package com.example.decorator.heritage;

public final class NotificadorWhatsApp extends NotificadorDecorator {
    public NotificadorWhatsApp(Notificador notificador) {
        super(notificador);
    }

    @Override
    public void send(String message) {
        super.send(message);
        sendWhatsApp(message);
    }

    private void sendWhatsApp(String message) {
        System.out.println("Sending WhatsApp with message: " + message);
    }
}

package com.example.decorator.heritage;

public abstract sealed class NotificadorDecorator implements Notificador permits NotificadorWhatsApp, NotificadorSMS {

    protected final Notificador objetoDecorado;

    protected NotificadorDecorator(Notificador objetoDecorado) {
        this.objetoDecorado = objetoDecorado;
    }

    @Override
    public void send(String mensagem) {
        // Delega o comportamento básico para o objeto envelopado
        objetoDecorado.send(mensagem);
    }
}

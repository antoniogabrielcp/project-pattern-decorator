package com.example.decorator.heritage;

public class NotificadorEmail implements Notificador{
    @Override
    public void send(String mensagem) {
        System.out.println("Enviando e-mail com a mensagem: " + mensagem);
    }
}

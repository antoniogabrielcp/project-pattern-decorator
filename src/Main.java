import com.example.decorator.functional.NotificatorFuncional;
import com.example.decorator.heritage.Notificador;
import com.example.decorator.heritage.NotificadorEmail;
import com.example.decorator.heritage.NotificadorSMS;
import com.example.decorator.heritage.NotificadorWhatsApp;

import java.util.function.Consumer;

public class Main {
  public static void main(String[] args) {
    // Criamos uma notificação simples por e-mail
    Notificador notificacaoCompleta = new NotificadorEmail();

    // Envelopamos dinamicamente com SMS e WhatsApp simultaneamente
    notificacaoCompleta = new NotificadorSMS(notificacaoCompleta);
    notificacaoCompleta = new NotificadorWhatsApp(notificacaoCompleta);

    // Dispara toda a cadeia de decoradores
    notificacaoCompleta.send("Atualização de Sistema Concluída!");

    String message = "Atualização de Sistema Concluída!";

    // Criamos o comportamento decorado combinando as funções
    System.out.println("Start notificator funcional");
    Consumer<String> notificacaoComplete = NotificatorFuncional.sendEmail
            .andThen(NotificatorFuncional.sendSMS)
            .andThen(NotificatorFuncional.sendWhatsApp);

    // Executa toda a cadeia de uma só vez
    notificacaoComplete.accept(message);
  }
}
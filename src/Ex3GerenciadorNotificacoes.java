interface Notificavel {
    void enviarNotificacao(String mensagem);
}

class EmailNotificacao implements Notificavel {
    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando e-mail: " + mensagem);
    }
}

class SMSNotificacao implements Notificavel {
    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando SMS: " + mensagem);
    }
}

class PushNotificacao implements Notificavel {
    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("Enviando Push Notification: " + mensagem);
    }
}

public class Ex3GerenciadorNotificacoes {
    public void enviar(Notificavel canal, String mensagem) {
        canal.enviarNotificacao(mensagem);
    }

    public static void main(String[] args) {
        Ex3GerenciadorNotificacoes g = new Ex3GerenciadorNotificacoes();
        g.enviar(new EmailNotificacao(), "Promoção: 50% de desconto!");
        g.enviar(new SMSNotificacao(), "Seu código é 123456.");
        g.enviar(new PushNotificacao(), "Você recebeu uma nova mensagem!");
    }
}

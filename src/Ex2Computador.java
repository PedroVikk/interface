interface DispositivoConectavel {
    void conectar();
    void desconectar();
    String getTipo();
}

class Teclado implements DispositivoConectavel {
    @Override
    public void conectar() {
        System.out.println("Teclado conectado ao computador.");
    }

    @Override
    public void desconectar() {
        System.out.println("Teclado desconectado.");
    }

    @Override
    public String getTipo() {
        return "Teclado";
    }
}

class Mouse implements DispositivoConectavel {
    @Override
    public void conectar() {
        System.out.println("Mouse conectado ao computador.");
    }

    @Override
    public void desconectar() {
        System.out.println("Mouse desconectado.");
    }

    @Override
    public String getTipo() {
        return "Mouse";
    }
}

class Impressora implements DispositivoConectavel {
    @Override
    public void conectar() {
        System.out.println("Impressora conectada via USB.");
    }

    @Override
    public void desconectar() {
        System.out.println("Impressora desconectada.");
    }

    @Override
    public String getTipo() {
        return "Impressora";
    }
}

public class Ex2Computador {
    public void conectarDispositivo(DispositivoConectavel dispositivo) {
        System.out.println("\nConectando " + dispositivo.getTipo() + "...");
        dispositivo.conectar();
    }

    public void desconectarDispositivo(DispositivoConectavel dispositivo) {
        System.out.println("Desconectando " + dispositivo.getTipo() + "...");
        dispositivo.desconectar();
    }

    public static void main(String[] args) {
        Ex2Computador pc = new Ex2Computador();
        DispositivoConectavel teclado = new Teclado();
        DispositivoConectavel mouse = new Mouse();
        DispositivoConectavel impressora = new Impressora();

        pc.conectarDispositivo(teclado);
        pc.conectarDispositivo(mouse);
        pc.conectarDispositivo(impressora);

        pc.desconectarDispositivo(mouse);
        pc.desconectarDispositivo(teclado);
    }
}

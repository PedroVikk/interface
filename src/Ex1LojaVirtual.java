interface MetodoPagamento {
    boolean pagar(double valor);
    String getNome();
}

class CartaoCredito implements MetodoPagamento {
    @Override
    public boolean pagar(double valor) {
        System.out.println("Verificando limite do cartão...");
        if (valor <= 1000) {
            System.out.println("Pagamento aprovado no cartão de crédito!");
            return true;
        } else {
            System.out.println("Limite insuficiente!");
            return false;
        }
    }

    @Override
    public String getNome() {
        return "Cartão de Crédito";
    }
}

class PayPal implements MetodoPagamento {
    @Override
    public boolean pagar(double valor) {
        System.out.println("Autenticando usuário PayPal...");
        System.out.println("Transferência de R$" + valor + " realizada com sucesso via PayPal!");
        return true;
    }

    @Override
    public String getNome() {
        return "PayPal";
    }
}

class Boleto implements MetodoPagamento {
    @Override
    public boolean pagar(double valor) {
        String codigo = "23793.38127.60002.345678.901234.567890";
        System.out.println("Gerando boleto no valor de R$" + valor);
        System.out.println("Código de barras: " + codigo);
        System.out.println("Pagamento pendente até confirmação do banco.");
        return true;
    }

    @Override
    public String getNome() {
        return "Boleto";
    }
}

class LojaVirtual {
    public void processarCompra(double valor, MetodoPagamento metodo) {
        System.out.println("\nProcessando compra de R$" + valor + " via " + metodo.getNome());
        if (metodo.pagar(valor)) {
            System.out.println("✅ Compra realizada com sucesso!\n");
        } else {
            System.out.println("❌ Falha ao processar o pagamento.\n");
        }
    }

    public static void main(String[] args) {
        LojaVirtual loja = new LojaVirtual();
        loja.processarCompra(500, new CartaoCredito());
        loja.processarCompra(1500, new CartaoCredito());
        loja.processarCompra(200, new PayPal());
        loja.processarCompra(300, new Boleto());
    }
}

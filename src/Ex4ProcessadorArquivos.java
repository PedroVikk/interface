interface LeitorArquivo {
    void lerArquivo(String caminhoArquivo);
    String getFormato();
}

class LeitorTXT implements LeitorArquivo {
    @Override
    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Lendo arquivo de texto: " + caminhoArquivo);
        System.out.println("Conteúdo: Este é um exemplo de arquivo TXT.");
    }

    @Override
    public String getFormato() {
        return "TXT";
    }
}

class LeitorCSV implements LeitorArquivo {
    @Override
    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Lendo arquivo CSV: " + caminhoArquivo);
        System.out.println("Colunas: Nome, Idade, Cidade");
        System.out.println("Linhas: João, 20, Goiânia | Maria, 22, Anápolis");
    }

    @Override
    public String getFormato() {
        return "CSV";
    }
}

class LeitorJSON implements LeitorArquivo {
    @Override
    public void lerArquivo(String caminhoArquivo) {
        System.out.println("Lendo arquivo JSON: " + caminhoArquivo);
        System.out.println("{ \"nome\": \"Pedro\", \"idade\": 21, \"cidade\": \"Goiânia\" }");
    }

    @Override
    public String getFormato() {
        return "JSON";
    }
}

public class Ex4ProcessadorArquivos {
    public void processar(LeitorArquivo leitor, String caminho) {
        System.out.println("\nProcessando arquivo formato " + leitor.getFormato());
        leitor.lerArquivo(caminho);
    }

    public static void main(String[] args) {
        Ex4ProcessadorArquivos p = new Ex4ProcessadorArquivos();
        p.processar(new LeitorTXT(), "documento.txt");
        p.processar(new LeitorCSV(), "dados.csv");
        p.processar(new LeitorJSON(), "config.json");
    }
}

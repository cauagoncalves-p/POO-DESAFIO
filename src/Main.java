public class Main {
    public static void main(String[] args) {
        Iphone iphone = new Iphone();

        // 🎵 Testando Reprodutor Musical
        System.out.println("=== Testando Reprodutor Musical ===");
        iphone.tocar(); // Nenhuma música ainda
        iphone.selecionarMusica("Amor de fim de tarde");
        iphone.tocar();
        iphone.pausar();

        // 📞 Testando Telefone
        System.out.println("\n=== Testando Telefone ===");
        iphone.ligar("11987654321");
        iphone.atender();
        iphone.iniciarCorreioVoz();

        // 🌐 Testando Navegador
        System.out.println("\n=== Testando Navegador ===");
        iphone.exibirPaginaUrl("www.google.com");
        iphone.adicionarNovaAba();
        iphone.atualizarPagina("www.github.com");
    }
}

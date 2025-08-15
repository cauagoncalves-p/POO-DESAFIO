public class Iphone implements ReprodutorMusical, NavegarNaInternet, AparelhoTelefonico {
    private String musica;
    private String numero;
    private String url;

    // Getters and Setters
    public String getMusica() { return musica; }
    public void setMusica(String musica) { this.musica = musica; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    // Music Player
    @Override
    public void tocar() {
        if (musica == null) {
            System.out.println("Selecione uma música para tocar.");
            return;
        }
        System.out.println("Tocando: " + musica);
    }

    @Override
    public void pausar() {
        if (musica == null) {
            System.out.println("Nenhuma música está tocando para pausar.");
            return;
        }
        System.out.println("Música pausada: " + musica);
    }

    @Override
    public void selecionarMusica(String musica) {
        this.musica = musica;
        System.out.println("Selecionada e tocando: " + musica);
    }

    // Telephone
    @Override
    public void ligar(String numero) {
        if (numero == null || numero.isBlank()) {
            System.out.println("Número inválido para ligação.");
            return;
        }
        this.numero = numero;
        System.out.println("Ligando para: " + numero);
    }

    @Override
    public void atender() {
        if (numero == null) {
            System.out.println("Nenhuma chamada recebida.");
            return;
        }
        System.out.println("Atendendo ligação de: " + numero);
    }

    @Override
    public void iniciarCorreioVoz() {
        if (numero == null) {
            System.out.println("Nenhum número para deixar recado.");
            return;
        }
        System.out.println("Deixe seu recado para: " + numero);
    }

    // Internet Browser
    @Override
    public void exibirPaginaUrl(String url) {
        if (url == null || url.isBlank()) {
            System.out.println("Digite um endereço de site válido.");
            return;
        }
        this.url = url;
        System.out.println("Acessando: " + url);
    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("Nova aba aberta.");
    }

    @Override
    public void atualizarPagina(String url) {
        if (url == null || url.isBlank()) {
            System.out.println("URL inválida para atualizar.");
            return;
        }
        this.url = url;
        System.out.println("Página atualizada: " + url);
    }
}

public class Atividade01 {

    public static void main(String[] args) {
        MensagemService mensagemService = new MensagemService();
        Impressora impressora = new Impressora();

        String texto = mensagemService.obterMensagem();
        impressora.imprimir(texto);
    }
}




public class Main {
    public static void main(String[] args) {

        SuporteHandler nivel1 = new SuporteNivel1();
        SuporteHandler nivel2 = new SuporteNivel2();
        SuporteHandler gerente = new GerenteSuporte();


        nivel1.setProximo(nivel2);
        nivel2.setProximo(gerente);


        System.out.println("--- Solicitação 1 ---");
        nivel1.atenderSolicitacao("basico");

        System.out.println("\n--- Solicitação 2 ---");
        nivel1.atenderSolicitacao("intermediario");

        System.out.println("\n--- Solicitação 3 ---");
        nivel1.atenderSolicitacao("critico");
    }
}
public class SuporteNivel1 extends SuporteHandler {
    @Override
    public void atenderSolicitacao(String nivelProblema) {
        if (nivelProblema.equalsIgnoreCase("basico")) {
            System.out.println("Nível 1: Problema simples resolvido!");
        } else if (proximo != null) {
            proximo.atenderSolicitacao(nivelProblema);
        }
    }
}


public class SuporteNivel2 extends SuporteHandler {
    @Override
    public void atenderSolicitacao(String nivelProblema) {
        if (nivelProblema.equalsIgnoreCase("intermediario")) {
            System.out.println("Nível 2: Problema técnico resolvido!");
        } else if (proximo != null) {
            proximo.atenderSolicitacao(nivelProblema);
        }
    }
}

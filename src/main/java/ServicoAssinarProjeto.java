public class ServicoAssinarProjeto implements TipoServico {
    private final static ServicoAssinarProjeto servicoAssinarProjeto = new ServicoAssinarProjeto();

    private ServicoAssinarProjeto() {
    }

    public static ServicoAssinarProjeto getServicoAssinarProjeto() {
        return servicoAssinarProjeto;
    }
}

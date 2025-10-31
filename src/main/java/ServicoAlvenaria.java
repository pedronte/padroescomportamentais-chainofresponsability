public class ServicoAlvenaria implements TipoServico {

    private final static ServicoAlvenaria servicoAlvenaria = new ServicoAlvenaria();

    private ServicoAlvenaria() {
    }

    public static ServicoAlvenaria getServicoAlvenaria() {
        return servicoAlvenaria;
    }
}
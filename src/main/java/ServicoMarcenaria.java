public class ServicoMarcenaria implements TipoServico {
    private final static ServicoMarcenaria servicoMarcenaria = new ServicoMarcenaria();

    private ServicoMarcenaria() {
    }

    public static ServicoMarcenaria getServicoMarcenaria() {
        return servicoMarcenaria;
    }
}

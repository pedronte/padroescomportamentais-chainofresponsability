public class ServicoHidraulico implements TipoServico {
    private final static ServicoHidraulico servicoHidraulico = new ServicoHidraulico();

    private ServicoHidraulico() {
    }

    public static ServicoHidraulico getServicoHidraulico() {
        return servicoHidraulico;
    }
}

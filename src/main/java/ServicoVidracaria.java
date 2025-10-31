public class ServicoVidracaria implements TipoServico {
    private final static ServicoVidracaria servicoVidracaria = new ServicoVidracaria();

    private ServicoVidracaria() {
    }

    public static ServicoVidracaria getServicoVidracaria() {
        return servicoVidracaria;
    }
}

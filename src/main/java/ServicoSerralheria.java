public class ServicoSerralheria implements TipoServico {
    private final static ServicoSerralheria servicoSerralheria = new ServicoSerralheria();

    private ServicoSerralheria() {
    }

    public static ServicoSerralheria getServicoSerralheria() {
        return servicoSerralheria;
    }
}

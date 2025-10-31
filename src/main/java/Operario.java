import java.util.ArrayList;

public abstract class Operario {
    protected ArrayList<TipoServico> listaDocumentos = new ArrayList<TipoServico>();
    private Operario proximoOperario;

    public Operario getProximoOperario() {
        return proximoOperario;
    }

    public void setProximoOperario(Operario proximoOperario) {
        this.proximoOperario = proximoOperario;
    }

    public abstract String getDescricaoCargo();

    public String realizarServico(Servico servico) {
        if (listaDocumentos.contains(servico.getTipoServico())) {
            return getDescricaoCargo();
        } else {
            if (proximoOperario != null) {
                return proximoOperario.realizarServico(servico);
            } else {
                return "Não realizado";
            }
        }
    }
}

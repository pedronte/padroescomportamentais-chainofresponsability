public class OperarioPedreiro extends Operario {
    public OperarioPedreiro(Operario proximoOperario) {
        listaDocumentos.add(ServicoAlvenaria.getServicoAlvenaria());
        setProximoOperario(proximoOperario);
    }

    public String getDescricaoCargo() {
        return "Pedreiro";
    }
}

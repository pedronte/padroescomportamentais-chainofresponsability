public class OperarioEngenheiro extends Operario {
    public OperarioEngenheiro(Operario proximoOperario) {
        listaDocumentos.add(ServicoAssinarProjeto.getServicoAssinarProjeto());
        setProximoOperario(proximoOperario);
    }

    public String getDescricaoCargo() {
        return "Engenheiro";
    }
}

public class OperarioVidraceiro extends Operario {
    public OperarioVidraceiro(Operario proximoOperario) {
        listaDocumentos.add(ServicoVidracaria.getServicoVidracaria());
        setProximoOperario(proximoOperario);
    }

    public String getDescricaoCargo() {
        return "Vidraceiro";
    }
}

public class OperarioMarceneiro extends Operario {
    public OperarioMarceneiro(Operario proximoOperario) {
        listaDocumentos.add(ServicoMarcenaria.getServicoMarcenaria());
        setProximoOperario(proximoOperario);
    }

    public String getDescricaoCargo() {
        return "Marceneiro";
    }
}

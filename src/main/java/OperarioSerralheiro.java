public class OperarioSerralheiro extends Operario {
    public OperarioSerralheiro(Operario proximoOperario) {
        listaDocumentos.add(ServicoSerralheria.getServicoSerralheria());
        setProximoOperario(proximoOperario);
    }

    public String getDescricaoCargo() {
        return "Serralheiro";
    }
}

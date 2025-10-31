import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ServicoTest {
    OperarioEngenheiro engenheiro;
    OperarioMarceneiro marceneiro;
    OperarioPedreiro pedreiro;
    OperarioSerralheiro serralheiro;
    OperarioVidraceiro vidraceiro;

    @BeforeEach
    void setUp() {
        engenheiro = new OperarioEngenheiro(null);
        vidraceiro = new OperarioVidraceiro(engenheiro);
        marceneiro = new OperarioMarceneiro(vidraceiro);
        serralheiro = new OperarioSerralheiro(marceneiro);
        pedreiro = new OperarioPedreiro(serralheiro);
    }

    @Test
    void deveRetornarPedreiroParaRealizarServicoAlvenaria() {
        assertEquals("Pedreiro", pedreiro.realizarServico(new Servico(ServicoAlvenaria.getServicoAlvenaria())));
    }

    @Test
    void deveRetornarEngenheiroParaRealizarServicoAssinaturaPro() {
        assertEquals("Engenheiro", pedreiro.realizarServico(new Servico(ServicoAssinarProjeto.getServicoAssinarProjeto())));
    }

    @Test
    void deveRetornarVidraceiroParaRealizarServicoVidracaria() {
        assertEquals("Vidraceiro", pedreiro.realizarServico(new Servico(ServicoVidracaria.getServicoVidracaria())));
    }

    @Test
    void deveRetornarMarceneiroParaRealizarServicoMarcenaria() {
        assertEquals("Marceneiro", pedreiro.realizarServico(new Servico(ServicoMarcenaria.getServicoMarcenaria())));
    }

    @Test
    void deveRetornarSerralheiroParaRealizarServicoSerralheria() {
        assertEquals("Serralheiro", pedreiro.realizarServico(new Servico(ServicoSerralheria.getServicoSerralheria())));
    }

    @Test
    void deveRetornarNaoRealizadoParaRealizarServicoHidraulico() {
        assertEquals("Não realizado", pedreiro.realizarServico(new Servico(ServicoHidraulico.getServicoHidraulico())));
    }
}

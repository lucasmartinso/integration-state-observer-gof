import org.integration.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MedicoTest {
    Plantao plantao;
    Medico medico;

    @BeforeEach
    void setUp() {
        plantao = new Plantao("Noite", new Date(0), new Date(43200000), "Cardiologia", 1500.0f);
        medico = new Medico("Medico 1", "123");
        medico.participar(plantao);
    }

    @Test
    void deveNotificarMedicoContratado() {
        plantao.notificarVaga();
        assertEquals("Medico 1, vaga disponivel no " + plantao.toString(), medico.getUltimaNotificacao());
    }

    @Test
    void deveNotificarMedicoBonificado() {
        assertTrue(medico.bonificar());
        plantao.notificarVaga();
        assertEquals("Medico 1, vaga disponivel no " + plantao.toString(), medico.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarMedicoAfastado() {
        assertTrue(medico.afastar());
        plantao.notificarVaga();
        assertEquals(null, medico.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarMedicoDenunciado() {
        assertTrue(medico.denunciar());
        plantao.notificarVaga();
        assertEquals(null, medico.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarMedicoDemitido() {
        assertTrue(medico.demitir());
        plantao.notificarVaga();
        assertEquals(null, medico.getUltimaNotificacao());
    }

    @Test
    void deveVoltarANotificarMedicoRecontratado() {
        medico.afastar();
        plantao.notificarVaga();
        assertEquals(null, medico.getUltimaNotificacao());

        medico.contratar();
        plantao.notificarVaga();
        assertEquals("Medico 1, vaga disponivel no " + plantao.toString(), medico.getUltimaNotificacao());
    }

    @Test
    void deveNotificarApenasMedicosDisponiveis() {
        Medico medico2 = new Medico("Medico 2", "456");
        medico2.participar(plantao);
        medico2.afastar();

        plantao.notificarVaga();

        assertEquals("Medico 1, vaga disponivel no " + plantao.toString(), medico.getUltimaNotificacao());
        assertEquals(null, medico2.getUltimaNotificacao());
    }
}
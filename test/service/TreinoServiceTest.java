package service;

import model.Treino;
import org.junit.Test;
import static org.junit.Assert.*;

public class TreinoServiceTest {

    @Test
    public void testNomeVazio() {

        TreinoService service = new TreinoService();

        Treino treino = new Treino();
        treino.setNome("");

        assertThrows(IllegalArgumentException.class, () -> {
            service.cadastrar(treino);
        });
    }
}
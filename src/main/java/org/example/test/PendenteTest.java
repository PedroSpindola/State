package org.example.test;

import org.example.state.Comanda;
import org.example.state.Concluido;
import org.example.state.Pendente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PendenteTest {
    private Comanda comanda;

    @BeforeEach
    public void setUp(){
        this.comanda = new Comanda();
    }

    @Test
    public void comandaPendenteNaoDeveReabrirComanda(){
        assertFalse(comanda.reabrirComanda());
    }
    @Test
    public void comandaPendenteDeveApagarComanda(){
        assertTrue(comanda.apagarComanda());
    }
    @Test
    public void comandaPendenteDeveIncluirItem(){
        assertTrue(comanda.incluirItem());
    }
    @Test
    public void comandaPendenteDeveRemoverItem(){
        assertTrue(comanda.removerItem());
    }
    @Test
    public void comandaPendenteDeveFecharComada(){
        assertTrue(comanda.fecharComanda());
        assertEquals(Concluido.getInstance(), comanda.getEstado());
    }
}

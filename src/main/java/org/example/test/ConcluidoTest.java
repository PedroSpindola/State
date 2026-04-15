package org.example.test;

import org.example.state.Comanda;
import org.example.state.Concluido;
import org.example.state.Pendente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConcluidoTest {

    private Comanda comanda;

    @BeforeEach
    public void setUp(){
        this.comanda = new Comanda();
    }
    @Test
    public void comandaConcluidaDeveReabrirComanda(){
        comanda.setEstado(Concluido.getInstance());
        assertTrue(comanda.reabrirComanda());
        assertEquals(Pendente.getInstance(),comanda.getEstado());
    }
    @Test
    public void comandaConcluidaDeveApagarComanda(){
        comanda.setEstado(Concluido.getInstance());
        assertTrue(comanda.apagarComanda());
    }
    @Test
    public void comandaConcluidaNaoDeveIncluirItem(){
        comanda.setEstado(Concluido.getInstance());
        assertFalse(comanda.incluirItem());
    }
    @Test
    public void comandaConcluidaNaoDeveRemoverItem(){
        comanda.setEstado(Concluido.getInstance());
        assertFalse(comanda.removerItem());
    }
    @Test
    public void comandaConcluidaNaoDeveFecharComada(){
        comanda.setEstado(Concluido.getInstance());
        assertFalse(comanda.fecharComanda());
    }
}

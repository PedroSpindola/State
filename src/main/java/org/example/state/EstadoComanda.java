package org.example.state;

public abstract class EstadoComanda {
    public boolean incluirItem(Comanda comanda){
        return false;
    }
    public boolean removerItem(Comanda comanda){
        return false;
    }
    public boolean reabrirComanda(Comanda comanda){
        return false;
    }
    public boolean fecharComanda(Comanda comanda){
        return false;
    }
    public boolean apagarComanda(Comanda comanda){
        return false;
    }
}

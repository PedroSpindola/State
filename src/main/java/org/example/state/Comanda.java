package org.example.state;

public class Comanda {

    private EstadoComanda estado;

    public Comanda(){
        this.estado = Pendente.getInstance() ;
    }

    public boolean incluirItem(){
        return estado.incluirItem(this);
    }
    public boolean removerItem(){
        return estado.removerItem(this);
    }
    public boolean reabrirComanda(){
        return estado.reabrirComanda(this);
    }
    public boolean fecharComanda(){
        return estado.fecharComanda(this);
    }
    public boolean apagarComanda(){
        return estado.apagarComanda(this);
    }

    public void setEstado(EstadoComanda estado) {
        this.estado = estado;
    }

    public EstadoComanda getEstado() {
        return estado;
    }
}

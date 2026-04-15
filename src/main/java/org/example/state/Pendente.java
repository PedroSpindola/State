package org.example.state;

public class Pendente extends EstadoComanda {

    private Pendente(){}

    private static Pendente instance = new Pendente();
    public static Pendente getInstance(){
        return instance;
    }
    public boolean incluirItem(Comanda comanda){
        return true;
    }
    public boolean removerItem(Comanda comanda){
        return true;
    }
    public boolean fecharComanda(Comanda comanda){
        comanda.setEstado(Concluido.getInstance());
        return true;
    }
    public boolean apagarComanda(Comanda comanda){
        return true;
    }
}

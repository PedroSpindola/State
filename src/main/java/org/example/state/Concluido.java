package org.example.state;

public class Concluido extends EstadoComanda{
    private Concluido(){}
    private static Concluido instance =  new Concluido();
    public static Concluido getInstance(){
        return instance;
    }
    public boolean reabrirComanda(Comanda comanda){
        comanda.setEstado(Pendente.getInstance());
        return true;
    }
    public boolean apagarComanda(Comanda comanda){
        return true;
    }
}

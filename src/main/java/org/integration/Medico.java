package org.integration;

import java.util.Observable;
import java.util.Observer;

public class Medico implements Observer {
    private String nome;
    private String crm;
    private MedicoEstado estado;
    private String ultimaNotificacao;

    public Medico(String nome, String crm) {
        this.nome = nome;
        this.crm = crm;
        this.estado = MedicoEstadoContratado.getInstance();
    }

    public void setEstado(MedicoEstado estado) {
        this.estado = estado;
    }

    public boolean contratar() {
        return estado.contratar(this);
    }

    public boolean demitir() {return estado.demitir(this);}

    public boolean afastar() {
        return estado.afastar(this);
    }

    public boolean denunciar() { return estado.denunciar(this);}

    public boolean bonificar() {return estado.bonificar(this);}

    public boolean transferir() { return estado.transferir(this);}

    public String getNomeEstado() {return estado.getEstado();}

    public String getNome() { return this.nome;}

    public String getCrm() { return this.crm;}

    public MedicoEstado getEstado() { return estado; }

    public String getUltimaNotificacao() {
        return this.ultimaNotificacao;
    }

    public void participar(Plantao plantao) {
        plantao.addObserver(this);
    }

    public void update(Observable plantao, Object arg) {
        if (estado.receberNotificacao()) {
            this.ultimaNotificacao = this.nome + ", vaga disponivel no " + plantao.toString();
        }
    }
}
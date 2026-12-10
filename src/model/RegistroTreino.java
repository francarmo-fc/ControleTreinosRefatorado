package model;

public class RegistroTreino {

    private int id;
    private String data;
    private String observacao;
    private int usuarioId;
    private int treinoId;

    public RegistroTreino() {
    }

    public RegistroTreino(int id, String data, String observacao,
            int usuarioId, int treinoId) {
        this.id = id;
        this.data = data;
        this.observacao = observacao;
        this.usuarioId = usuarioId;
        this.treinoId = treinoId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getTreinoId() {
        return treinoId;
    }

    public void setTreinoId(int treinoId) {
        this.treinoId = treinoId;
    }
}
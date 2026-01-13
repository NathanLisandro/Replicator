package database.model;

//id BIGSERIAL primary key,
//direcao_origem VARCHAR(150) not null,
//direcao_destino VARCHAR(150) not null,
//usuario_origem VARCHAR(45) not null,
//usuario_destino VARCHAR(45) not null,
//senha_origem VARCHAR(45) not null,
//habilitado boolean default true,
//processo_id BIGINT not null

public class ReplicacaoDirecao {
    private long id;
    private String direcao_origem;
    private String direcao_destino;
    private String usuario_origem;
    private String usuario_destino;
    private String senha_origem;
    private boolean habilitado;
    private long processo_id;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDirecao_origem() {
        return direcao_origem;
    }

    public void setDirecao_origem(String direcao_origem) {
        this.direcao_origem = direcao_origem;
    }

    public String getDirecao_destino() {
        return direcao_destino;
    }

    public void setDirecao_destino(String direcao_destino) {
        this.direcao_destino = direcao_destino;
    }

    public String getUsuario_origem() {
        return usuario_origem;
    }

    public void setUsuario_origem(String usuario_origem) {
        this.usuario_origem = usuario_origem;
    }

    public String getUsuario_destino() {
        return usuario_destino;
    }

    public void setUsuario_destino(String usuario_destino) {
        this.usuario_destino = usuario_destino;
    }

    public String getSenha_origem() {
        return senha_origem;
    }

    public void setSenha_origem(String senha_origem) {
        this.senha_origem = senha_origem;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public long getProcesso_id() {
        return processo_id;
    }

    public void setProcesso_id(long processo_id) {
        this.processo_id = processo_id;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

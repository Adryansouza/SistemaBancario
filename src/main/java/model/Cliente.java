package model;

public abstract class Cliente {

    private String nome;
    private String documento;
    private String telefone;
    private String endereco;

    private OperacoesBanco conta = new OperacoesBanco();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public OperacoesBanco getConta() {
        return conta;
    }

    public void setConta(OperacoesBanco conta) {
        this.conta = conta;
    }


    public abstract String getTipoCliente();

    public void setTipoCliente(String tipoCliente) {
    }
}
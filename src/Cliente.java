public class Cliente {

    String name ;
    String phone;



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    private OperacoesBanco conta = new OperacoesBanco(); 

    // NOVO MÉTODO GETTER:
    public OperacoesBanco getConta() {
        return this.conta;
    }
}


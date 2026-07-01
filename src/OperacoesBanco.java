import java.math.BigDecimal;
import java.util.Scanner;

public class OperacoesBanco extends Cliente {
    Scanner scanner = new Scanner(System.in);
    private BigDecimal saldo = BigDecimal.ZERO;

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public void DepositarSaldo() {
        System.out.println("Digite o valor a ser depositado: ");
        var valorDeposito = new BigDecimal(scanner.next());

        if (valorDeposito.compareTo(BigDecimal.ZERO) > 0) {
            this.saldo = this.saldo.add(valorDeposito);
            System.out.println("Deposito concluido, seu saldo agora e de: " + saldo);
        } else {
            System.out.println("Digite um valor valido maior que R$1,00");
        }
    }

    public void consultarSaldo() {
        System.out.println("Seu saldo atual e de: R$ " + this.saldo);
    }

    public void SacarSaldo() {
        System.out.println("Seu saldo atual e de: " + saldo);
        System.out.println("--------------------------------");
        System.out.println("Digite o valor para saque:");
        var valorSaque = new BigDecimal(scanner.next());

        if (valorSaque.compareTo(BigDecimal.ZERO) > 0 && valorSaque.compareTo(this.saldo) <= 0) {
            this.saldo = this.saldo.subtract(valorSaque);
            System.out.println("Saque concluido com sucesso, seu saldo atual e de R$ " + saldo);
        } else {
            System.out.println("Saldo insuficiente ou valor invalido.");
        }
    }
}

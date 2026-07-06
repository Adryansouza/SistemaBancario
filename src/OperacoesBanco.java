import java.math.BigDecimal;
import java.util.Scanner;

public class OperacoesBanco {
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
        try {
            var valorDeposito = new BigDecimal(scanner.nextLine());
            BigDecimal valorMinimo = new BigDecimal("1.00");

            if (valorDeposito.compareTo(valorMinimo) >= 0) {
                this.saldo = this.saldo.add(valorDeposito);
                System.out.println("Deposito concluido, seu saldo agora e de: " + saldo);
            } else {
                System.out.println("Digite um valor valido maior ou igual a R$1,00");
            }
        } catch (Exception e) {
            System.out.println("Digite um numero valido");
        }
    }

    public void consultarSaldo() {
        System.out.println("Seu saldo atual e de: R$ " + this.saldo);
    }

    public void SacarSaldo() {
        System.out.println("Seu saldo atual e de: " + saldo);
        System.out.println("--------------------------------");
        System.out.println("Digite o valor para saque:");
        try {
            var valorSaque = new BigDecimal(scanner.nextLine());

            if (valorSaque.compareTo(BigDecimal.ZERO) > 0 && valorSaque.compareTo(this.saldo) <= 0) {
                this.saldo = this.saldo.subtract(valorSaque);
                System.out.println("Saque concluido com sucesso, seu saldo atual e de R$ " + saldo);
            } else {
                System.out.println("Saldo insuficiente ou valor invalido.");
            }
        } catch (Exception e) {
            System.out.println("Valor invalido, digite um valor valido");
        }
    }
}

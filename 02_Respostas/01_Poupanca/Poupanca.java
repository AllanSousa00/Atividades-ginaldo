public class Poupanca {
    int anos;
    double juros;
    double deposito;

    public Poupanca(int anos, double juros, double deposito) {
        this.anos = anos;
        this.juros = juros / 100; // transformei porcentagem em numero normal
        this.deposito = deposito;
    }

    public double calculaTotal() {
        double total = 0;

        // cada ano tem 12 meses, pelo menos isso eu lembro kkk
        for (int i = 0; i < anos * 12; i++) {
            total = total + deposito;
            total = total + (total * juros);
        }

        return total;
    }
}

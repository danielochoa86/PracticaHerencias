public class Cuenta {
    protected double saldo;
    protected String banco;

    public Cuenta(String banco, double saldo) {
        this.banco = banco;
        this.saldo = saldo;
    }

    //getters

    public double getSaldo() {
        return saldo;
    }

    public String getBanco() {
        return banco;
    }

    //setters
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public String toString() {
        return "La cuenta en el banco " +
                banco + '\'' + " tiene saldo: " +
                saldo;
    }

    public boolean equals(Cuenta micuenta){
        return banco.equals(micuenta.banco) &&
                saldo == micuenta.getSaldo();
    }

    public void depositar(double deposito){
        saldo = saldo + deposito;
        System.out.println("Nuevo saldo:" + saldo);
    }

    public void retirar(double retiro){
        saldo = saldo - retiro;
        System.out.println("Nuevo saldo:" + saldo);
    }

}

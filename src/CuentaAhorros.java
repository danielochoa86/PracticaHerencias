public class CuentaAhorros extends Cuenta{

    public CuentaAhorros(String banco, double saldo) {
        super(banco, saldo);
    }

    public void retirar(double retiro){
        if (saldo - retiro >= 100) {
            super.retirar(retiro);
            toString();
        } else {
            System.out.println("El retiro no es permitido.");
        }
    }
}

public class Main {
    public static void main(String[] args){

        Perro perrito  = new Perro("Doggo",10,4,"SRD", "perro");
        Gato gatito = new Gato("Gatito",1,4,"Gato","¡miau!");

        gatito.maullar();

        EmpleadoHR hremployee = new EmpleadoHR("Pepe","Pérez","HR",2000);
        Empleado newhire = new Empleado("Carlos","Alvarez","Programador",5000);

        hremployee.contratarEmpleado(newhire);

        CuentaAhorros micuenta = new CuentaAhorros("BAC",200);
        micuenta.depositar(10);
        micuenta.retirar(100);
        micuenta.retirar(150);

        Rectangulo mirectangulo = new Rectangulo("Rectángulo", 2,2);
        Circulo miCirculo = new Circulo("Círculo",6,6);
        mirectangulo.calcularPerimetro();
        mirectangulo.calcularArea();
        miCirculo.calcularArea();
        miCirculo.calcularPerimetro();

    }

}

public class EmpleadoHR extends Empleado{

    public EmpleadoHR(String nombre, String apellidos, String puesto, double PAGO_HORA) {
        super(nombre, apellidos, puesto, PAGO_HORA = 4000);
    }

    public void contratarEmpleado(Empleado newhire){
        System.out.println(newhire.toString() + " contratado con un salario de: ₡" + "\'" +
                newhire.calcularSalario());
    }
}

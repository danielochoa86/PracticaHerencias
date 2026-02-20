public class Empleado {
    protected String nombre;
    protected String apellidos;
    protected String puesto;
    protected int HORAS_TRABAJADAS_DIA = 9;
    protected double PAGO_HORA;

    //constructor
    public Empleado(String nombre, String apellidos, String puesto, double PAGO_HORA) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.puesto = puesto;
        this.PAGO_HORA = PAGO_HORA;
    }

    //getter

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getPuesto() {
        return puesto;
    }

    public double getPAGO_HORA(){
        return PAGO_HORA;
    }

    //setter

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void setPAGO_HORA(double PAGO_HORA){
        this.PAGO_HORA = PAGO_HORA;
    }

    public String toString() {
        return "Empleado: " +
                "• Nombre= " + nombre + " " + apellidos + '\'' +
                "• Puesto= " + puesto;
    }

    //metodo
    public void trabajar(){
        System.out.println(nombre + " trabaja.");
    }

    public double calcularSalario(){
        return HORAS_TRABAJADAS_DIA * getPAGO_HORA() * 30;
    }


}

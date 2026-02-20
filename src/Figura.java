public class Figura {
    protected double arg1;
    protected double arg2;
    protected String nombre;

    public Figura(String nombre, double arg1, double arg2) {
        this.nombre = nombre;
        this.arg1 = arg1;
        this.arg2 = arg2;
    }
    //getters
    public double getArg1() {
        return arg1;
    }

    public double getArg2() {
        return arg2;
    }
    //setters.


    public void setArg1(double arg1) {
        this.arg1 = arg1;
    }

    public void setArg2(double arg2) {
        this.arg2 = arg2;
    }

    public void calcularArea(){
        System.out.println("El área del " + nombre + "es: " + arg1 * arg2);
    }
    public void calcularPerimetro(){
        System.out.println("El perímetro del " + nombre + "es: " + arg1 + arg2);
    }
}

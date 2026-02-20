public class Rectangulo extends Figura{
    public Rectangulo(String nombre, double arg1, double arg2) {
        super(nombre, arg1, arg2);
    }

    public void calcularPerimetro(){
        //super.calcularPerimetro();
        double perimetro = 2*arg1 + 2*arg2;
        System.out.println("El perímetro del rectángulo es: " + perimetro);
    }
}

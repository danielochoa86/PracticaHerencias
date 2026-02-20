public class Circulo extends Figura{
    public Circulo(String nombre, double arg1, double arg2) {
        super(nombre, arg1, arg2);
    }

    public void calcularArea(){
        //super.calcularArea();
        double area = Math.PI * arg1 * arg1;
        System.out.println("El área del círculo es: " + area);
    }

    public void calcularPerimetro(){
        //super.calcularPerimetro();
        double perimetro = 2 * Math.PI * arg1;
        System.out.println("El perímetro del círculo es: " + perimetro);
    }
}

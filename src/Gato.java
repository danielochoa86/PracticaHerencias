import java.util.Objects;

public class Gato extends Animal{
    private String sonido;

    public Gato(String nombre, int anosvida, int patas, String especie, String sonido) {
        super(nombre, anosvida, patas, especie);
        this.sonido = sonido;
    }

    public String getSonido() {
        return sonido;
    }

    public void setSonido(String sonido) {
        this.sonido = sonido;
    }

    public String toString() {
        return "Gato{" +
                "sonido='" + sonido + '\'' +
                '}';
    }

    //methods
    public void maullar(){
        super.hacerSondnio();
        System.out.println(getSonido());
    }
}

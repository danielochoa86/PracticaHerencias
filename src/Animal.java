public class Animal {
    protected String nombre;
    protected int anosvida;
    protected int patas;
    protected String especie;

    public Animal(String nombre, int anosvida, int patas, String especie) {
        this.nombre = nombre;
        this.anosvida = anosvida;
        this.patas = patas;
        this.especie = especie;
    }

    //getters
    public String getNombre() {
        return nombre;
    }

    public int getAnosvida() {
        return anosvida;
    }

    public int getPatas() {
        return patas;
    }

    public String getEspecie() {
        return especie;
    }

    //setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setAnosvida(int anosvida) {
        this.anosvida = anosvida;
    }

    public void setPatas(int patas) {
        this.patas = patas;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

        public String toString() {
        return "Animal" +
                "nombre= '" + nombre + '\'' +
                ", anosvida= " + anosvida +
                ", patas= " + patas +
                ", especie= " + especie;
    }

    public boolean equals(Animal animalcomparar) {
        return nombre.equals(animalcomparar.nombre) &&
                anosvida == animalcomparar.anosvida &&
                patas == animalcomparar.patas;
    }

    public void hacerSondnio(){
        System.out.println("El sonido que hace el animal es: ");
    }


}

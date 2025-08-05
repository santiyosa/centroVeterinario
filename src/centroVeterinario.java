public class centroVeterinario {
    private String nit;
    private String nombre;

    public centroVeterinario(){

    }

    public centroVeterinario(String nit, String nombre) {
        this.nombre = nombre;
        this.nit = nit;
    }

    public void mostrarInformacion() {
        System.out.println("Centro Veterinario patitas con amor: " + nombre);
        System.out.println("Centro Veterinario huellitas : " +nit);
    }

    public String getNit() {
        return this.nit;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

public class mago extends Personaje {
    private String habilidad;
    
    public mago(String nombre, int edad, String tipo, String habilidad) {
        super(nombre, edad, tipo);
    }
    public String getHabilidad() {
        return "Acceso restringido a la habilidad";
    }
    public String setHabilidad(String habilidad) {
        this.habilidad = habilidad;
        return habilidad;
    }
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Habilidad: " + getHabilidad());
    }
    
}

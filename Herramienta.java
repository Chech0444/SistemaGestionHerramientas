public class Herramienta{
    String nombre;
    String funcion;
    int codigo; 
    boolean estado;

    public Herramienta(String nombre, String funcion, boolean estado, int codigo){
        this.nombre = nombre;
        this.funcion = funcion;
        this.codigo = codigo;
        this.estado = estado;
    }

    public void mostrarInformacion(){
        System.out.println("El nombre es: " + this.nombre);
        System.out.println("Su funcion es: " + this.funcion);
        System.out.println("El codigo es: " + this.codigo);
        System.out.println("El estado de la herramienta es: " + this.estado);
    }
}
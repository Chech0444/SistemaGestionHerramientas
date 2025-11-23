public class Asignacion {
    String nombrePersona;

    public Asignacion(String nombrePersona){
        this.nombrePersona = nombrePersona;
    }

    public void asignar(Herramienta h, int tiempoDias){
        System.out.println("A la persona " + this.nombrePersona + " se le va asignar la herramienta " + h.nombre + " por un tiempo de " + tiempoDias + " dias");
        h.estado = false;
    }
}

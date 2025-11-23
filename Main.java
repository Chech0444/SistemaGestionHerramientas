public class Main {
    public static void main(String[] args) {
        Mantenimiento lista = new Mantenimiento();

        Herramienta h1 = new Herramienta("Martillo", "Clavar", true, 1111);
        Herramienta h2 = new Herramienta("Taladro", "Perforar", true, 1112);
        Herramienta h3 = new Herramienta("Pala", "recoger", false, 1113);

        lista.listaH.add(h1);
        lista.listaH.add(h2);
        lista.listaH.add(h3);

        h1.mostrarInformacion();

        Asignacion p = new Asignacion("Checho");
        p.asignar(h1, 14);

        h1.mostrarInformacion();

        lista.mostrarLista();

        for(Herramienta h : lista.listaH){
            if(h.estado == false){
                System.out.println("La herramienta " + h.nombre + " esta en mantenimiento");
            }
        }
    }
}

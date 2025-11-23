import java.util.ArrayList;

public class Mantenimiento {
    ArrayList<Herramienta> listaH;

    public Mantenimiento(){
        listaH = new ArrayList<>();
    }

    public void mostrarLista(){
        for(Herramienta h : listaH){
            System.out.println(h.codigo);
        }
    }
 }

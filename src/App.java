import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Stack;
public class App {
    public static void main(String[] args) throws Exception {
        Accions accion1 = new Accions(1,"Escribir título"); 
        Accions accion2 = new Accions(2,"Escribir párrafo");
        Accions accion3 = new Accions(3,"Borrar párrafo");

        Stack<Accions> acciones = new Stack<>();
        acciones.push(accion1);
        acciones.push(accion2);
        acciones.push(accion3);
        System.out.println("Acciones Iniciales:");
        for(Accions a: acciones){
            System.out.println(a.accion);

        }


        //Deshaz la última accion.
        System.out.println("---------------");
        System.out.println("Deshaciendo la última acción:");
        acciones.pop();
        for(Accions a: acciones){
            System.out.println(a.accion);
        }
        // peek
        System.out.println("----------------");
        System.out.println("La siguiente acción a deshacer es:");
        System.out.println(acciones.peek().accion);

        //Acciones que quedan en la pila
        System.out.println("----------------------");
        System.out.println("Acciones que quedan en la pila:");
        for(Accions a: acciones){
            System.out.println(a.accion);

        }
        
    }
}

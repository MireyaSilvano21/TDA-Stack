public class Accions {
   protected int id;
   protected String accion;

    public int getid(){return id;}
    public void setid(int id){this.id = id;}

    public String getAccion(){return accion;}
    public void setAccion(String accion){this.accion= accion;}

    public Accions(int id, String accion){
        this.id = id;
        this.accion = accion;

    }

    void mostrarInfo(){
        System.out.println("Id: " + this.id + " accion:"+this.accion);
    }
}

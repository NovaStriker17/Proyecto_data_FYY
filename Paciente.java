import java.util.LinkedList;
//clase que representa al paciente
public class Paciente extends Persona {
    private LinkedList<Citas> historial;
    //se almacena las visitas medicas en el orden que se completen

    private int prioridad; //bono
    private long llegada; // el orden de llegada

    public Paciente(int id, String name) {
        super(id, name);
        historial = new LinkedList<>();
    }

    public void addVisita(Citas cita) {
        historial.add(cita);
        //se anade al final del historial medico
    }

    public LinkedList<Citas> getHistorial() {
        return historial;
    }

//bono
    public int getPrior(){
        return prioridad;
    }
    public void setPrioridad(int prioridad){
        this.prioridad=prioridad;
    }
    public long getLlegada(){
        return llegada;
    }
    public void setLlegada(long llegada){
        this.llegada = llegada;
    }
}
import java.util.LinkedList;

public class Paciente extends Persona {
    private LinkedList<Citas> historial;
    private int prioridad; //bono

    public Paciente(int id, String name) {
        super(id, name);
        historial = new LinkedList<>();
    }

    public void addVisita(Citas cita) {
        historial.add(cita);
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
}
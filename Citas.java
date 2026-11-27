import java.time.LocalDateTime;
//clase que representa las citas o visitas medicas
public class Citas {
    private int id;
    private Paciente paciente;
    private Doctor doctor;
    private LocalDateTime dia; //almacena fecha y hora del dia
    private boolean completada; //la cita fue completada?

    public Citas(int id, Paciente paciente, Doctor doctor, LocalDateTime dia) {
        this.id = id;
        this.paciente = paciente;
        this.doctor = doctor;
        this.dia = dia;
        completada = false; 
    }

    public int getID() { return id; }

    public Paciente getPaciente() { return paciente; }

    public Doctor getDoctor() { return doctor; }

    public LocalDateTime getDia() { return dia; }

    public boolean isComplete() { return completada; }

    public void completar() { completada = true; }

    @Override //como se presenta la informacion de una cita
    public String toString() {
        String estado;
        if(completada){estado="Completed";}
        else{estado="Pending";}

        return id + " | " + paciente.getName()
                + " | " + doctor.getName()
                + " | " + dia+" | "+estado;
    }
}


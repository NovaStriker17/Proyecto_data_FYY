import java.util.HashSet;

public class Doctor extends Empleado {
    private String especialidad;
    private HashSet<Paciente> pacientes;

    public Doctor(int id, String name, String especialidad) {
        super(id, name);
        this.especialidad = especialidad;
        pacientes = new HashSet<>();
    }

    public String getEspecialidad() { return especialidad; }

    public void addPaciente(Paciente paciente) {
        pacientes.add(paciente);
    }

    public HashSet<Paciente> getPacientes() { return pacientes; }
}
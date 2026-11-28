import java.util.HashSet;
//clase que representa  aun doctor
public class Doctor extends Empleado {
    private String especialidad;
    private HashSet<Paciente> pacientes;
    //un HashSet es utilizado para almacenar los pacientes del dr.
    //y evitar que el mismo paciente apareca mas de una vez

    public Doctor(int id, String name, String especialidad) {
        super(id, name);
        this.especialidad = especialidad;
        pacientes = new HashSet<>();
    }

    public String getEspecialidad() { return especialidad; }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void addPaciente(Paciente paciente) {
        pacientes.add(paciente);
    }

    public HashSet<Paciente> getPacientes() { return pacientes; }
}
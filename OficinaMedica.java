import java.util.*;
import java.time.*;

public class OficinaMedica{
    private LinkedList<Doctor> doctores;
    private ArrayList<Nurse> nurses;
    private ArrayList<Secre> secres;
    private HashMap<Integer, Empleado> empleados;
    private HashMap<Integer,Paciente> pacientes;
    private Queue<Paciente> esperaQueue;
    private HashSet<Paciente> checkedIn;
    private TreeMap<LocalDate,ArrayList<Citas>> citas;
    private HashSet<Doctor> disponibilidadDr;
    private HashMap<Doctor,Paciente> visitasActivas;
    private Stack<Citas> citasCompletadas;

public OficinaMedica(){
    doctores=new LinkedList<>();
    nurses=new ArrayList<>();
    secres=new ArrayList<>();
    pacientes=new HashMap<>();
    empleados=new HashMap<>();
    esperaQueue=new LinkedList<>();
    checkedIn=new HashSet<>();
    citas=new TreeMap<>();
    disponibilidadDr=new HashSet<>();
    visitasActivas=new HashMap<>();
    citasCompletadas=new Stack<>();
    }


 // 1. Registrar Paciente

 public void registrarPaciente(int id, String name){
    if(pacientes.containsKey(id)){
        System.out.println("Patient exists.");
        return;
    }
    pacientes.put(id, new Paciente(id, name));
    System.out.println("Patient registered successfully.");
 }

 // 2. Registrar Empleado

 public void registrarEmpleado(Empleado empleado){
    if(empleados.containsKey(empleado.getID())){
        System.out.println("Employee exists.");
        return;
    }
    empleados.put(empleado.getID(),empleado);
    if(empleado instanceof Doctor){
        Doctor doctor=(Doctor) empleado;
        doctores.add(doctor);
        disponibilidadDr.add(doctor);
    }
    else if(empleado instanceof Nurse){
        nurses.add((Nurse)empleado);
    }
    else if(empleado instanceof Secre){
        secres.add((Secre)empleado);
    }
    System.out.println("Employee registered.");
 }

 // 3. Sacar una Cita

 public void sacarCitas(int id, int pID,int drID, LocalDateTime date){
    Paciente paciente=pacientes.get(pID);
    Empleado empleado=empleados.get(drID);
    if(paciente==null||!(empleado instanceof Doctor)){
        System.out.println("Invalid statement.");
        return;
    }
    Doctor doctor=(Doctor) empleado;

    for(ArrayList<Citas> fila:citas.values()){
        for(Citas c:fila){
            if(c.getID()==id){
                System.out.println("This person is already appointed.");
                return;
            }
            if(c.getDia().equals(date)&&c.getDoctor()==doctor||c.getPaciente()==paciente){
                System.out.println("Unavailable: conflict in time.");
                return;
                //evita doble calendarizacion
            }
        }
    }
    
    Citas cita=new Citas(id,paciente,doctor,date);
    LocalDate dia=date.toLocalDate();

    if(!citas.containsKey(dia)){
        citas.put(dia,new ArrayList<>());
    }
    citas.get(dia).add(cita);
    //se coordina la cita al ponerle fecha
    System.out.println("Appointment scheduled.");
 }
}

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
    private PriorityQueue<Paciente> urge;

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
    urge=new PriorityQueue<>(new Comparator<Paciente>() {
        @Override 
        public int compare(Paciente a,Paciente b){
            return b.getPrior()-a.getPrior();
        }
    });
    }


 // 1. Registrar Paciente Nuevo

 public void registrarPaciente(Paciente paciente){
    if(pacientes.containsKey(paciente.getID())){ //verifica si el paciente ya esta registrado
        System.out.println("Patient exists.");
        return;
    }
    pacientes.put(paciente.getID(),paciente);
    System.out.println("Patient registered successfully.");
 }



 // 2. Registrar Empleado Nuevo

 public void registrarEmpleado(Empleado empleado){
    if(empleados.containsKey(empleado.getID())){ //verifica si el empleado ya esta registrado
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
    else{
        System.out.println("Invalid employee type.");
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
            if(c.getDia().equals(date)&&(c.getDoctor()==doctor||c.getPaciente()==paciente)){ //considera conflictos cuando coinciden fecha y hora, doctor o el pacientew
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



 // 4. Cancelar cita

public void cancelCita(int id){
    for(ArrayList<Citas> fila:citas.values()){
        Iterator<Citas>it=fila.iterator();
        while(it.hasNext()){
            Citas c=it.next();
            if(c.getID()==id&& !c.isComplete()){
                it.remove();
                System.out.println("Appointment cancelled.");
                return;
            }
        }
    }
    System.out.println("Appointment not found.");
}



//5. CheckIn

public void checkInP(int id){
    Paciente paciente=pacientes.get(id);
    if(paciente==null){
        System.out.println("Patient not found.");
        return;
    }
    if(checkedIn.contains(paciente)){
        System.out.println("Already checked in.");
        return; //evita tener check ins repetidos
    }
    checkedIn.add(paciente);
    System.out.println("Checked in completed.");
}




//6. lista de espera

public void listaEsperaQueue(int id){
    Paciente paciente=pacientes.get(id);
    if(paciente==null||!checkedIn.contains(paciente)){
        System.out.println("Please check in first.");
        return;
    }
    esperaQueue.offer(paciente);
    System.out.println("Added to waiting list.");
}



//7. URGENCIA!!! (bono)

public void registrarUrge(int id,int prioridad){
    Paciente p=pacientes.get(id);
    if(p==null){
        System.out.println("Patient not found.");
        return;
    }
    if(urge.contains(p)){
        System.out.println("Already registered in urgent waiting list.");
        return; //evita que se registre un paciente en urgencias mas de una vez
    }
    p.setPrioridad(prioridad);
    urge.add(p);
    System.out.println("Added to urgent waiting list.");
}
public Paciente atendUrge(){ //atenderlos
    return urge.poll();
}


// 8. Asignar paciente a un Dr.

public void assignPDr(int drID){
    Empleado empleado=empleados.get(drID);
    if(!(empleado instanceof Doctor)||!disponibilidadDr.contains(empleado)){
        System.out.println("Doctor not available.");
        return;
    }
    Doctor doctor=(Doctor)empleado;
    Paciente paciente;
    if(!urge.isEmpty()){
        paciente=atendUrge();
        esperaQueue.remove(paciente);
    }
    else{
        paciente=esperaQueue.poll();
    }
    if(paciente==null){
        System.out.println("No patients waiting.");
        return;
    }
    visitasActivas.put(doctor, paciente);
    disponibilidadDr.remove(doctor);
    System.out.println("Patient assigned to doctor.");
}



//9. Registro Medico

public void registroMed(int drID){
    Empleado empleado=empleados.get(drID);
    if(!(empleado instanceof Doctor)){
        System.out.println("Doctor was not found.");
        return;
    }
    Doctor doctor=(Doctor)empleado;
    Paciente paciente=visitasActivas.get(doctor);
    if(paciente==null){
        System.out.println("No active visit.");
        return;
        }
    Citas visita=null;
    ArrayList<Citas>hoy=citas.get(LocalDate.now());
    if(hoy!=null){
        for(Citas c:hoy){
            if(c.getPaciente()==paciente&&c.getDoctor()==doctor&&!c.isComplete()){
                visita=c;
                break;
            }
        }
    }
    if(visita==null){
        visita=new Citas(-1,paciente,doctor,LocalDateTime.now());
    }
    visita.completar();
    paciente.addVisita(visita);
    visitasActivas.remove(doctor);
    checkedIn.remove(paciente);
    disponibilidadDr.add(doctor);
    System.out.println("Medical visit registered.");
}




    //10. Historial Clinico Paciente

public void histMed(int id){
    Paciente paciente=pacientes.get(id);
    if(paciente==null){
        System.out.println("Patient not found.");
        return;
    }
    if(paciente.getHistorial().isEmpty()){
        System.out.println("No medical history.");
        return;
    }
    for(Citas c:paciente.getHistorial()){
        System.out.println(c);
    }
}



//11. Medico por Especialidad

public void espDr(String especialidad){
    boolean e=false;
    for(Doctor doctor:doctores){
        if(doctor.getEspecialidad().equalsIgnoreCase(especialidad)){
            System.out.println(doctor);
            e=true;
        }
    }
    if(!e){
        System.out.println("No doctors found.");
    }
}



//12. Pacientes en Espera

public void showLE(){
  if(urge.isEmpty()&&esperaQueue.isEmpty()){
    System.out.println("No patients are waiting.");
    return;
  }
  System.out.println("Emergency waiting list:");
  for(Paciente p:urge){
    System.out.println(p);
  }
  System.out.println("Appointed waiting list:");
  for(Paciente p:esperaQueue){
    if(!urge.contains(p)){
        System.out.println(p);
    }
  }
}



//13. Meds disponibles

public void dispDr(){
    if(disponibilidadDr.isEmpty()){
        System.out.println("No doctors are available.");
        return;
    }
    for(Doctor doctor:disponibilidadDr){
        System.out.println(doctor+"-"+doctor.getEspecialidad());
    }
}



//14. Citas del dia

public void ladelDia(){
    LocalDate hoy=LocalDate.now();
    if(!citas.containsKey(hoy)||citas.get(hoy).isEmpty()){
        System.out.println("No appointments for today.");
        return;
    }
    ArrayList<Citas>dl=citas.get(hoy);
    for(Citas c:dl){
        System.out.println(c);
    }
}

public void lasdelDiaCompleted(){
    if(citasCompletadas.isEmpty()){
        System.out.println("No completed appointments today.");
        return;
    }
    System.out.println(citasCompletadas.peek());
}
}
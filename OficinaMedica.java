import java.util.*;
import java.time.*;

public class OficinaMedica{
    private LinkedList<Doctor> doctores; //permite add o remove 
    private ArrayList<Nurse> nurses; 
    private ArrayList<Secre> secres;
    private HashMap<Integer, Empleado> empleados;
    //relaciona el ID con el empleado para facilitar busqueda

    private HashMap<Integer,Paciente> pacientes;
    //misma logica que lo anteiror, pero entre ID y paciente

    private Queue<Paciente> esperaQueue; 
    //mantiene orden FIFO de pacientes

    private HashSet<Paciente> checkedIn; 
    //no permite duplicados de pacientes

    private TreeMap<LocalDate,ArrayList<Citas>> citas;
    //el TreeMap organiza las citas por fecha y el ArrayLis
    //ayuda  a almacenar varias ciras en un mismo dia

    private HashSet<Doctor> disponibilidadDr;
    private HashMap<Doctor,Paciente> visitasActivas;
    //relaciona dr. ocupado con el paciente atendido

    private Stack<Citas> citasCompletadas;
    //Stack almacena las visitas en orden LIFO

    private PriorityQueue<Paciente> urge;
    private long contadorLlegada;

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
    
    //esta parte ayuda a establecer el orden de atencion que se le 
    //va a dar a los pacientes de urgencia, donde un numero mayor
    //representa una prioridad mayor
    urge=new PriorityQueue<>(new Comparator<Paciente>() {
        @Override 
        public int compare(Paciente a,Paciente b){
            int c=Integer.compare(b.getPrior(),a.getPrior());
            if(c!=0){return c;}
            return Long.compare(a.getLlegada(),b.getLlegada());
        }
    });
    }


 // 1. Registrar Paciente Nuevo

 public void registrarPaciente(Paciente paciente){

    //verifica que el ID sea positivo y el nombre no este vacio
    if(paciente.getID()<=0||paciente.getName().isBlank()){
        System.out.println("Invalid patient information.");
        return;
    }

    //verifica si el ID ya existe en el HashMap
    if(pacientes.containsKey(paciente.getID())){ //verifica si el paciente ya esta registrado
        System.out.println("Patient exists.");
        return;
    }

    //almacena el ID como llave y el objeto Paciente como valor
    pacientes.put(paciente.getID(),paciente);
    System.out.println("Patient registered successfully.");
 }



 // 2. Registrar Empleado Nuevo

 public void registrarEmpleado(Empleado empleado){

    //valida la info del empleado
    if(empleado.getID()<=0||empleado.getName().isBlank()){
        System.out.println("Invalid employee information.");
        return;
    }

    //evita registrar empleados con un ID existende
    if(empleados.containsKey(empleado.getID())){ //verifica si el empleado ya esta registrado
        System.out.println("Employee exists."); 
        return;
    }

    //instanceof identifica el tipo de empleado
    if(empleado instanceof Doctor){
        Doctor doctor=(Doctor) empleado; //casting de Empleado a Doctor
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
        return;
    }

    //registra al empleado en el HashMap usando su ID como llave
    empleados.put(empleado.getID(),empleado);
    System.out.println("Employee registered.");
 }




 // 3. Sacar una Cita

 public void sacarCitas(int id, int pID,int drID, LocalDateTime date){
    
    //verifica que el ID sea valido
    if(id<=0){
        System.out.println("Invalid appointment ID:");
        return;
    }

    //evita sacar citas en fechas u horas pasadas
    if(date.isBefore(LocalDateTime.now())){
        System.out.println("Error: that time is in the past!");
        return;
    }
    Paciente paciente=pacientes.get(pID);
    Empleado empleado=empleados.get(drID);

    //verifica que el paciente exista y que el empleado sea un doctor
    if(paciente==null||!(empleado instanceof Doctor)){
        System.out.println("Invalid statement.");
        return;
    }
    Doctor doctor=(Doctor) empleado;

    for(ArrayList<Citas> fila:citas.values()){ //recorre las citas del TreeMap
        for(Citas c:fila){

            //evita registrar dos citas con el mismo ID
            if(c.getID()==id){
                System.out.println("Appointment ID already exists.");
                return;
            }

            //evita conflictos de horario para el mismo doctor o paciente
            if(c.getDia().equals(date)&&(c.getDoctor()==doctor||c.getPaciente()==paciente)){ //considera conflictos cuando coinciden fecha y hora, doctor o el pacientew
                System.out.println("Unavailable: conflict in time.");
                return;
            }
        }
    }
    
    Citas cita=new Citas(id,paciente,doctor,date);
    LocalDate dia=date.toLocalDate(); //solo la fecha va a ser llave en el TreeMap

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

        //Iterator permite recorrer y eliminar elementos de la lista
        //durante el recorrido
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
        return; //verifica si el paciente ya hizo check in
    }
    checkedIn.add(paciente); //anade al paciente al HashSet
    System.out.println("Checked in completed.");
}




//6. lista de espera

public void listaEsperaQueue(int id){
    Paciente paciente=pacientes.get(id);

    //verifica que el paciente exista y haya hecho check in
    if(paciente==null||!checkedIn.contains(paciente)){
        System.out.println("Please check in first.");
        return;
    }

    //evita que un paciente este duplicado en las filas
    //o que siga registrado mientras es atentitdo
    if(esperaQueue.contains(paciente)||urge.contains(paciente)||visitasActivas.containsValue(paciente)){
        System.out.println("Patient already waiting or being attended.");
        return;
    }
    esperaQueue.offer(paciente); //lo anade al final (FIFO)
    System.out.println("Added to waiting list.");
}



//7. URGENCIA!!! (bono)

public void registrarUrge(int id,int prioridad){
    Paciente p=pacientes.get(id);
    if(p==null){
        System.out.println("Patient not found.");
        return;
    }

    //evita duplicados en urgencias y pacientes que ya estan siendo
    //atendidos
    if(urge.contains(p)||visitasActivas.containsValue(p)){
        System.out.println("Patient already registered in urgent waiting list or it's being attended.");
        return; //evita que se registre un paciente en urgencias mas de una vez
    }

    //verifica que la prioridad sea (+) ya que == urgencias
    if(prioridad < 1 || prioridad > 5){
        System.out.println("Invalid priority. Use a scale from 1 to 5.");
        return;
    }
    esperaQueue.remove(p);
    p.setPrioridad(prioridad);
    p.setLlegada(contadorLlegada++);
    urge.add(p);
    System.out.println("Added to urgent waiting list.");
}
public Paciente atendUrge(){ 
    return urge.poll(); 
    //retira y devuelve al paciente de mayor prioridad
}


// 8. Asignar paciente a un Dr.

public void assignPDr(int drID){
    Empleado empleado=empleados.get(drID);

    //verifica que sea doctor y que tenga disponibilidad
    if(!(empleado instanceof Doctor)||!disponibilidadDr.contains(empleado)){
        System.out.println("Doctor not available.");
        return;
    }
    Doctor doctor=(Doctor)empleado;
    Paciente paciente;

    //se atienden primero a los de urgencia
    if(!urge.isEmpty()){
        paciente=atendUrge();
        esperaQueue.remove(paciente);
    }
    else{ //si no hay urgencia se atiende al primer paciente
        paciente=esperaQueue.poll();
    }
    if(paciente==null){
        System.out.println("No patients waiting.");
        return;
    }
    visitasActivas.put(doctor, paciente);//relaciona al doctor con el paciente
    disponibilidadDr.remove(doctor); //esta ocupado? pa'fuera!
    doctor.addPaciente(paciente);
    //registra al paciente en el conjunto de pacientes del doctor
    
    System.out.println(paciente.getName()+" assigned to Dr. "+doctor.getName());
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
    paciente.addVisita(visita); //actualiza historial medico del paciente
    citasCompletadas.push(visita); // la visita va en la cima del Stack
    visitasActivas.remove(doctor); //elimina la relacion doctor-paciente
    checkedIn.remove(paciente); //se da de alta al paciente
    disponibilidadDr.add(doctor); //vuelve que estamos rush!
    System.out.println("Medical visit registered for "+paciente.getName());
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
        //muestra las visitas en el orden que fueron registradas
    }
}



//11. Medico por Especialidad

public void espDr(String especialidad){
    boolean e=false;
    //variable para indicar si se encontro algun doctor

    for(Doctor doctor:doctores){
        if(doctor.getEspecialidad().equalsIgnoreCase(especialidad)){
            //compara especialidades sin distinguir mayusculas y minusculas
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

  //se crea una copia para mostrar los pacientes por prioridad
  //sin eliminarlos de la fila original
  PriorityQueue<Paciente>copia=new PriorityQueue<>(urge);

  while(!copia.isEmpty()){
    Paciente p=copia.poll();
    System.out.println(p+" | Priority: "+p.getPrior());
  }
  System.out.println("Appointed waiting list:");
  for(Paciente p:esperaQueue){ //recorre la fila en orden FIFO!
    if(!urge.contains(p)){
        System.out.println(p);
    }
  }
}



//13. Meds disponibles

public void dispDr(){

    //hay medicos disponibles?
    if(disponibilidadDr.isEmpty()){
        System.out.println("No doctors are available.");
        return;
    }

    //recorre el HashSet de doctores disponibles y muestra su
    //info y especialidad
    for(Doctor doctor:disponibilidadDr){
        System.out.println(doctor+"-"+doctor.getEspecialidad());
    }
}



//14. Citas del dia

public void ladelDia(){
    LocalDate hoy=LocalDate.now();
    //obtiene la fecha actual de la computadora

    //verifica si existen citas para el dia actual
    if(!citas.containsKey(hoy)||citas.get(hoy).isEmpty()){
        System.out.println("No appointments for today.");
        return;
    }
    ArrayList<Citas>dl=citas.get(hoy); //el de la fecha actual

    //ordena las citas por hora utilizando un Comparador
    dl.sort(new Comparator<Citas>(){
        @Override 
        public int compare(Citas a,Citas b){
            return a.getDia().compareTo(b.getDia());
        }
    });
    for(Citas c:dl){
        System.out.println(c);
        //las citas se muestran en orden cronologico
    }
}

public void lasdelDiaCompleted(){

    //verifica si existen visitas copmpletadas en el Stack
    if(citasCompletadas.isEmpty()){
        System.out.println("No completed appointments today.");
        return;
    }
    System.out.println(citasCompletadas.peek());
    //devuelve el elemento en la cima del Stack sin eliminarlo
}

//cosita extra


//enseñar pacientes
public void showP() {
    System.out.println("\nREGISTERED PATIENTS");
    System.out.println("Total patients: " + pacientes.size());
    for (Paciente p:pacientes.values()){
        System.out.println(p);
    }
}

//enseñar pacientes
public void showEmp(){
    System.out.println("\nREGISTERED EMPLOYEES");
    System.out.println("Total employees: "+empleados.size());

    for(Empleado e:empleados.values()){
        if (e instanceof Doctor){
            Doctor d=(Doctor)e;
            System.out.println(d+" | Doctor | "+d.getEspecialidad());
        }
        else if(e instanceof Nurse){
            System.out.println(e+" | Nurse");
        }
        else if(e instanceof Secre){
            System.out.println(e+" | Secretary");
        }
    }
}

//editar pacientes
public void editP(int id,String name){
    Paciente p=pacientes.get(id);
    if(p==null){
        System.out.println("Patient not found.");
        return;
    }
    if(name.isBlank()){
        System.out.println("Invalid name.");
        return;
    }
    p.setName(name);
    System.out.println("Patient updated successfully.");
}

//editar empleados
public void editEmp(int id, String name){
    Empleado e=empleados.get(id);
    if(e==null){
        System.out.println("Employee not found.");
            return;
    }
    if(name.isBlank()){
        System.out.println("Invalid name.");
        return;
    }
    e.setName(name);
    System.out.println("Employee updated successfully.");
}

//editar especialidad doctor

public void editEspDr(int id, String especialidad){
    Empleado e=empleados.get(id);
    if(!(e instanceof Doctor)){
        System.out.println("Doctor not found.");
        return;
    }
    Doctor d=(Doctor)e;
    d.setEspecialidad(especialidad);
    System.out.println("Specialty updated successfully.");
}

//eliminar paciente

public void elimP(int id){
    Paciente p=pacientes.get(id);
    if(p==null){
        System.out.println("Patient not found.");
        return;
    }
    if(visitasActivas.containsValue(p)){
        System.out.println("Patient is being attended.");
        return;
    }
    esperaQueue.remove(p);
    urge.remove(p);
    checkedIn.remove(p);

    for(ArrayList<Citas>f:citas.values()){
        f.removeIf(c->c.getPaciente()==p&&!c.isComplete());
    }
    pacientes.remove(id);
    System.out.println("Patient removed successfully.");
}

//eliminar empleado

public void elimEmp(int id){
    Empleado e=empleados.get(id);

    if(e==null){
        System.out.println("Employee not found.");
        return;
    }
    if(e instanceof Doctor){
        Doctor d=(Doctor)e;


        if(visitasActivas.containsKey(d)){
        System.out.println("Doctor is busy.");
        return;
        } 

        for(ArrayList<Citas>f:citas.values()){
        f.removeIf(c->c.getDoctor()==d&&!c.isComplete());   
    }
    doctores.remove(d);
    disponibilidadDr.remove(d);
    }
    else if(e instanceof Nurse){
        nurses.remove(e);
    }
    else if(e instanceof Secre){
        secres.remove(e);
    }
    empleados.remove(id);
    System.out.println("Employee removed successfully.");    
}

//mostrar todos los registros

public void showRegi(){
    showP();
    showEmp();
}
}
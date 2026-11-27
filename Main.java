import java.util.*;
import java.time.*;

public class Main {
    public static void main(String[] args){
        Scanner i=new Scanner(System.in);
        OficinaMedica o=new OficinaMedica();

        int opcion=-1;
        while(opcion!=0){
            System.out.println("\n===================================");
            System.out.println("        MEDICAL OFFICE SYSTEM");
            System.out.println("=====================================");

            System.out.println("\nPATIENT AND EMPLOYEE MANAGEMENT");
            System.out.println("1. Register new patient");
            System.out.println("2. Register new employee");

            System.out.println("\nAPPOINTMENTS");
            System.out.println("3. Schedule appointment");
            System.out.println("4. Cancel appointment");

            System.out.println("\nPATIENT CARE");
            System.out.println("5. Patient check in");
            System.out.println("6. Add patient to waiting list");
            System.out.println("7. Register emergency patient");
            System.out.println("8. Assign patient to doctor");
            System.out.println("9. Register medical visit");

            System.out.println("\nRECORDS AND INFORMATION");
            System.out.println("10. Patient medical history");
            System.out.println("11. Doctor by specialty");
            System.out.println("12. Waiting patients");
            System.out.println("13. Available doctors");
            System.out.println("14. Today's appointments");

            System.out.println("\n0. Exit");
            System.out.println("======================================");

            System.out.println("Select an option: ");
            opcion=i.nextInt();
            i.nextLine();

            switch(opcion){
                case 1:{
                    System.out.println("Enter patient ID: ");
                    int id=i.nextInt();
                    i.nextLine();
                    System.out.println("Enter patient name: ");
                    String name=i.nextLine();
                    o.registrarPaciente(new Paciente(id, name));
                    break;
                }
                case 2:{
                    System.out.println("Enter employee ID: ");
                    int id=i.nextInt();
                    i.nextLine();
                    System.out.println("Enter employee name: ");
                    String name=i.nextLine();
                    System.out.println("1. Doctor");
                    System.out.println("2. Nurse");
                    System.out.println("3. Secretary");
                    System.out.println("Select employee type: ");
                    int tipo=i.nextInt();
                    i.nextLine();
                    if(tipo==1){
                        System.out.println("1. General Ophthalmology");
                        System.out.println("2. Pediatric Ophthalmology");
                        System.out.println("3. Neuro-ophthalmology");
                        System.out.println("4. Retinologist");
                        System.out.println("Select specialty: ");
                        int type=i.nextInt();
                        i.nextLine();
                        String especialidad;
                        if(type==1){especialidad="General Ophthalmology";}
                        else if(type==2){especialidad="Pediatric Ophthalmology";}
                        else if(type==3){especialidad="Neuro-ophthalmology";}
                        else if(type==4){especialidad="Retinologist";}
                        else{System.out.println("Invalid answer.");
                            break;
                        }
                        o.registrarEmpleado(new Doctor(id,name,especialidad));
                    }
                    else if(tipo==2){o.registrarEmpleado(new Nurse(id,name));}
                    else if(tipo==3){o.registrarEmpleado(new Secre(id,name));}
                    else{System.out.println("Invalid employee type.");}
                    break;
                }
                case 3:{
                    System.out.println("Enter appointment ID: ");
                    int id=i.nextInt();
                    System.out.println("Enter patient ID: ");
                    int pID=i.nextInt();
                    System.out.println("Enter doctor ID: ");
                    int drID=i.nextInt();
                    i.nextLine();
                    System.out.println("Enter date (YYYY-MM-DD): ");
                    LocalDate dia=LocalDate.parse(i.nextLine());
                    System.out.println("Enter time (HH:MM): ");
                    LocalTime hora=LocalTime.parse(i.nextLine());
                    LocalDateTime date=LocalDateTime.of(dia,hora);
                    o.sacarCitas(id, pID, drID, date);
                    break;
                }
                case 4:{
                    System.out.println("Enter appointment ID: ");
                    int id=i.nextInt();
                    o.cancelCita(id);
                    break;
                }
                case 5:{
                    System.out.println("Enter patient ID: ");
                    int id=i.nextInt();
                    o.checkInP(id);
                    break;
                }
                case 6:{
                    System.out.println("Enter patient ID: ");
                    int id=i.nextInt();
                    o.listaEsperaQueue(id);
                    break;
                }
                case 7:{
                    System.out.println("Enter patient ID: ");
                    int id=i.nextInt();
                    System.out.println("Enter emergency priority: ");
                    int prioridad=i.nextInt();
                    o.registrarUrge(id, prioridad);
                    break;
                }
                case 8:{
                    System.out.println("Enter doctor ID: ");
                    int id=i.nextInt();
                    o.assignPDr(id);
                    break;
                }
                case 9:{
                    System.out.println("Enter doctor ID: ");
                    int drID=i.nextInt();
                    o.registroMed(drID);
                    break;
                }
                case 10:{
                    System.out.println("Enter patient ID: ");
                    int id=i.nextInt();
                    o.histMed(id);
                    break;
                }
                case 11:{
                    System.out.println("1. General Ophthalmology");
                    System.out.println("2. Pediatric Ophthalmology");
                    System.out.println("3. Neuro-ophthalmology");
                    System.out.println("4. Retinologist");
                    System.out.println("Select specialty: ");
                    int type=i.nextInt();
                    String especialidad;
                    if(type==1){especialidad="General Ophthalmology";}
                    else if(type==2){especialidad="Pediatric Ophthalmology";}
                    else if(type==3){especialidad="Neuro-ophthalmology";}
                    else if(type==4){especialidad="Retinologist";}
                    else{System.out.println("Invalid answer: ");
                        break;
                    }
                    o.espDr(especialidad);
                    break;
                }
                case 12:{
                    o.showLE();
                    break;
                }
                case 13:{
                    o.dispDr();
                    break;
                }
                case 14:{
                    o.ladelDia();
                    break;
                }
                case 0:{
                    System.out.println("Exiting Medical Office System.");
                    break;
                }
                default:{
                    System.out.println("Invalid option.");
                    break;
                }

            }

        }
        i.close();
    }
}


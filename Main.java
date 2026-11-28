import java.time.*;
import java.util.*;
//importa las herramientas para trabajar con las fechas y horas

public class Main {


    //permite validar que el usuario introduzca un numero entero 
    //permitiendo un nuevo intento cada vez que introduzca un dato 
    // //incorrecto
    public static int leerInt(Scanner i){
        while(true){
            try{
                return i.nextInt();
            }
            catch(InputMismatchException e){
                System.out.println("Invalid input. Try again: ");
                i.nextLine();
            }
        }
    }


    //convierte el texto introducido por el usuario en una fecha y
    //repite la lectura si el formato o la fecha son invalidos
    public static LocalDate leerFecha(Scanner i){
        while(true){
            try{
                return LocalDate.parse(i.nextLine());
            }
            catch(DateTimeException e){
                System.out.println("Invalid date. Try again (YYYY-MM-DD): ");
            }
        }
    }

    //convierte el texto introducido en una hora y
    //permite corregir la entrada si la hora es invalida
    public static LocalTime leerHora(Scanner i){
        while(true){
            try{
                return LocalTime.parse(i.nextLine());
            }
            catch(DateTimeException e){
                System.out.println("Invalid time. Try again (HH:MM): ");
            }
        }
    }
    public static void main(String[] args){
        Scanner i=new Scanner(System.in);

        //objeto que maneja las operaciones de la oficina medica
        OficinaMedica o=new OficinaMedica();

        //valor inicial que permite comenzar el ciclo del menu
        int opcion=-1;

        //mantiene el programa activo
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
            System.out.println("15. Manage registered records");

            System.out.println("\n0. Exit");
            System.out.println("======================================");

            System.out.println("Select an option: ");
            opcion=leerInt(i);
            i.nextLine();

            switch(opcion){
                case 1:{
                    System.out.println("Enter patient ID: ");
                    int id=leerInt(i);
                    i.nextLine();
                    System.out.println("Enter patient name: ");
                    String name=i.nextLine();
                    o.registrarPaciente(new Paciente(id, name));
                    break;
                }
                case 2:{
                    System.out.println("Enter employee ID: ");
                    int id=leerInt(i);
                    i.nextLine();
                    System.out.println("Enter employee name: ");
                    String name=i.nextLine();
                    System.out.println("1. Doctor");
                    System.out.println("2. Nurse");
                    System.out.println("3. Secretary");
                    System.out.println("Select employee type: ");
                    int tipo=leerInt(i);
                    i.nextLine();
                    if(tipo==1){
                        System.out.println("1. General Ophthalmology");
                        System.out.println("2. Pediatric Ophthalmology");
                        System.out.println("3. Neuro-ophthalmology");
                        System.out.println("4. Retinologist");
                        System.out.println("Select specialty: ");
                        int type=leerInt(i);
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
                    int id=leerInt(i);
                    System.out.println("Enter patient ID: ");
                    int pID=leerInt(i);
                    System.out.println("Enter doctor ID: ");
                    int drID=leerInt(i);
                    i.nextLine();
                    System.out.println("Enter date (YYYY-MM-DD): ");
                    LocalDate dia=leerFecha(i);
                    System.out.println("Enter time (HH:MM): ");
                    LocalTime hora=leerHora(i);
                    LocalDateTime date=LocalDateTime.of(dia,hora);
                    o.sacarCitas(id, pID, drID, date);
                    break;
                }
                case 4:{
                    System.out.println("Enter appointment ID: ");
                    int id=leerInt(i);
                    o.cancelCita(id);
                    break;
                }
                case 5:{
                    System.out.println("Enter patient ID: ");
                    int id=leerInt(i);
                    o.checkInP(id);
                    break;
                }
                case 6:{
                    System.out.println("Enter patient ID: ");
                    int id=leerInt(i);
                    o.listaEsperaQueue(id);
                    break;
                }
                case 7:{
                    System.out.println("Enter patient ID: ");
                    int id=leerInt(i);
                    System.out.println("Enter emergency priority: ");
                    int prioridad=leerInt(i);
                    o.registrarUrge(id, prioridad);
                    break;
                }
                case 8:{
                    System.out.println("Enter doctor ID: ");
                    int id=leerInt(i);
                    o.assignPDr(id);
                    break;
                }
                case 9:{
                    System.out.println("Enter doctor ID: ");
                    int drID=leerInt(i);
                    o.registroMed(drID);
                    break;
                }
                case 10:{
                    System.out.println("Enter patient ID: ");
                    int id=leerInt(i);
                    o.histMed(id);
                    break;
                }
                case 11:{
                    System.out.println("1. General Ophthalmology");
                    System.out.println("2. Pediatric Ophthalmology");
                    System.out.println("3. Neuro-ophthalmology");
                    System.out.println("4. Retinologist");
                    System.out.println("Select specialty: ");
                    int type=leerInt(i);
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
                    System.out.println("Today's appointments: ");
                    o.ladelDia();
                    System.out.println("\nMost recent completed visit:");
                    o.lasdelDiaCompleted();
                    break;
                }
                case 15:{
                    int seleccion=-1;
                    while(seleccion!=0){
                        System.out.println("\n===================================");
                        System.out.println("      MANAGE REGISTERED RECORDS");
                        System.out.println("=====================================");
                        o.showRegi();
                        System.out.println("\n1. Edit patient name");
                        System.out.println("2. Edit employee name");
                        System.out.println("3. Edit doctor specialty");
                        System.out.println("4. Remove patient");
                        System.out.println("5. Remove employee");
                        System.out.println("0. Return to main menu");
                        System.out.println("\nSelect an option: ");
                        seleccion=leerInt(i);
                        i.nextLine();
                        switch(seleccion){
                            case 1:{
                                System.out.println("Enter patient ID: ");
                                int id=leerInt(i);
                                i.nextLine();
                                System.out.println("Enter new name: ");
                                String name=i.nextLine();
                                o.editP(id, name);
                                break;
                            }
                            case 2:{
                                System.out.println("Enter employee ID: ");
                                int id=leerInt(i);
                                i.nextLine();
                                System.out.println("Enter new name: ");
                                String name=i.nextLine();
                                o.editEmp(id, name);
                                break;
                            }
                            case 3:{
                                System.out.println("Enter doctor ID: ");
                                int id=leerInt(i);
                                System.out.println("1. General Ophthalmology");
                                System.out.println("2. Pediatric Ophthalmology");
                                System.out.println("3. Neuro-ophthalmology");
                                System.out.println("4. Retinologist");
                                System.out.println("Select new specialty: ");
                                int type=leerInt(i);
                                String especialidad;
                                if(type==1){especialidad="General Ophthalmology";}
                                else if(type==2){especialidad="Pediatric Ophthalmology";}
                                else if(type==3){especialidad="Neuro-ophthalmology";}
                                else if(type==4){especialidad="Retinologist";}
                                else{System.out.println("Invalid option.");
                                    break;
                                }
                                o.editEspDr(id, especialidad);
                                break;
                            }
                            case 4:{
                                System.out.println("Enter patient ID: ");
                                int id=leerInt(i);
                                o.elimP(id);
                                break;
                            }
                            case 5:{
                                System.out.println("Enter employee ID: ");
                                int id=leerInt(i);
                                o.elimEmp(id);
                                break;
                            }
                        }
                    }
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


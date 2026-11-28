# Proyecto_data_FYY

# Sistema de Manejo de Consultas Médicas

Proyecto de Estructuras de Datos · CIIC4020 · Sección 020 · Universidad de Puerto Rico, Recinto de Mayagüez

Repositorio: https://github.com/NovaStriker17/Proyecto_data_FYY

**Integrantes del grupo:**
- Fe Díaz-López
- Yaret H. Figueroa-Cruz
- Yadiel J. Soto-Pérez

---

## 1. Título del proyecto

**Sistema de Manejo de Consultas Médicas** (Medical Office System) para una oficina oftálmica en Mayagüez.

## 2. Descripción

Es un programa de consola en Java que maneja la información de los pacientes, los empleados y las citas de una oficina oftálmica. La oficina tiene oftalmólogos en cuatro especialidades (oftalmología general, oftalmología pediátrica, neurooftalmología y retina), además de enfermeros y secretarias.

El sistema sigue el recorrido típico de un paciente: la secretaria lo registra, el paciente hace check-in y entra a la fila de espera, un médico disponible lo atiende y la visita queda guardada en su historial clínico. Los pacientes de urgencia se atienden antes que la fila regular según su prioridad, que se decide por su posición en la escala de urgencia del 1 al 5 (bono). También permite sacar y cancelar citas, ver las citas del día, buscar médicos por especialidad y editar o eliminar registros.

### Estructuras de datos utilizadas

| Requisito | Estructura | Razón |
|---|---|---|
| Médicos en la consulta | `LinkedList<Doctor>` | Es fácil añadir o eliminar médicos. |
| Enfermeras y secretarias | `ArrayList<Nurse>`, `ArrayList<Secre>` | Guardan los registros del personal. |
| Empleados y pacientes por ID | `HashMap<Integer, …>` | La búsqueda por ID es rápida (O(1) en promedio) y los IDs son únicos. |
| Pacientes esperando | `Queue<Paciente>` (LinkedList) | Atiende en orden FIFO (first-in, first-out). |
| Pacientes de urgencia (bono) | `PriorityQueue<Paciente>` | Atiende primero al de mayor prioridad. Si dos pacientes tienen la misma prioridad, pasa primero el que llegó antes. |
| Historial médico del paciente | `LinkedList<Citas>` | Guarda las visitas en el orden en que ocurrieron. |
| Pacientes del médico / check-in | `HashSet<Paciente>` | Evita pacientes duplicados. |
| Citas médicas | `TreeMap<LocalDate, ArrayList<Citas>>` | Mantiene las citas organizadas por fecha. |
| Médicos disponibles | `HashSet<Doctor>` | Determina rápido si un médico está disponible. |
| Visitas en curso | `HashMap<Doctor, Paciente>` | Relaciona cada médico ocupado con el paciente que atiende. |
| Citas completadas recientemente | `Stack<Citas>` | Usa orden LIFO: la visita más reciente queda en el tope. |

### Enfoque y lógica

Separamos la interfaz de la lógica. `Main` solo muestra el menú y valida lo que escribe el usuario. `OficinaMedica` contiene todas las estructuras de datos, y cada operación del enunciado es un método propio. Las personas se modelan con herencia (`Persona → Paciente / Empleado → Doctor, Nurse, Secre`), así que cada empleado se guarda una sola vez en el `HashMap` por ID y también en la lista de su tipo.

Un paciente pasa por varios estados: **registrado**, **check-in** (`HashSet`), **en espera** (`Queue` o `PriorityQueue`), **en visita** (`HashMap<Doctor, Paciente>`) y **visita completada** (historial y `Stack`). Antes de cada cambio de estado se valida que sea posible. Por ejemplo, no se puede añadir a la fila a un paciente sin check-in, ni registrar dos veces en la fila a uno que ya está esperando o en visita, ni asignar un paciente a un doctor que está ocupado.

### Trade-offs y eficiencia

- **HashMap contra una lista para buscar por ID:** el `HashMap` busca en O(1) promedio, mientras que una lista necesitaría O(n). A cambio usa más memoria y no guarda ningún orden, pero aquí el orden no hace falta.
- **TreeMap para las citas:** mantiene las fechas ordenadas y encuentra las citas de un día en O(log n). Un `HashMap` sería un poco más rápido, pero no ordena las fechas. Dentro de cada día usamos un `ArrayList` porque un día tiene pocas citas, y se ordena por hora solo cuando se muestran.
- **PriorityQueue para urgencias:** inserta y saca al más urgente en O(log n). Una lista ordenada costaría O(n) por cada inserción.
- **Stack para las visitas completadas:** deja ver la más reciente en O(1) con `peek()`.
- **HashSet para disponibilidad y check-in:** verifica si un elemento está y evita duplicados en O(1).
- **Limitaciones conocidas:** para buscar o cancelar una cita por su ID se recorren todas las citas (O(n)). Se podría añadir un `HashMap<Integer, Citas>` a cambio de mantener dos estructuras sincronizadas. Además, los datos se guardan solo en memoria.

### Extensiones (bono)

- Atención de pacientes de urgencia por prioridad, en una escala del 1 al 5 con desempate por orden de llegada.
- Opción 15, *Manage registered records*: muestra todos los registros y permite editar nombres y especialidades o eliminar pacientes y empleados. Al eliminar, se limpian también la fila, urgencias, el check-in y las citas pendientes, y no se puede eliminar a un paciente o un doctor que esté en una visita activa.
- Validación de toda la entrada: números, fechas y horas inválidas, IDs repetidos, citas en el pasado y conflictos de horario.

### Archivos del proyecto

- `Main.java`: el menú principal y la lectura y validación de los datos que entra el usuario.
- `OficinaMedica.java`: contiene todas las estructuras de datos y las operaciones del sistema.
- `Persona.java`: la clase padre, con ID y nombre. De ella heredan `Paciente.java` y `Empleado.java`.
- `Doctor.java`, `Nurse.java` y `Secre.java`: los tipos de empleado.
- `Citas.java`: representa una cita o visita médica (ID, paciente, doctor, fecha y hora, y estado).

## 3. Instalación

1. Instale el **JDK 11 o más reciente** (el proyecto se probó con Java 21). Para verificarlo, corra:
   ```bash
   java -version
   javac -version
   ```
2. Descargue el proyecto:
   ```bash
   git clone https://github.com/NovaStriker17/Proyecto_data_FYY.git
   cd Proyecto_data_FYY
   ```
   También puede usar *Code → Download ZIP* en GitHub y descomprimir la carpeta.
3. Compile todos los archivos:
   ```bash
   javac *.java
   ```
4. Ejecute el programa:
   ```bash
   java Main
   ```

También puede abrir la carpeta en VS Code (con el *Extension Pack for Java*) o en otro IDE y presionar *Run* en `Main.java`.

## 4. Uso

Al ejecutar el programa aparece el menú principal. Escriba el número de la opción y presione Enter. Si entra un dato inválido, el programa le pide que lo intente otra vez.

| Opción | Función | Opción | Función |
|---|---|---|---|
| 1 | Registrar paciente nuevo | 9 | Registrar la visita médica |
| 2 | Registrar empleado (doctor, enfermero o secretaria) | 10 | Historial clínico del paciente |
| 3 | Sacar una cita | 11 | Buscar médico por especialidad |
| 4 | Cancelar una cita | 12 | Mostrar pacientes en espera |
| 5 | Check-in del paciente | 13 | Mostrar médicos disponibles |
| 6 | Añadir paciente a la fila de espera | 14 | Citas de hoy y última visita completada |
| 7 | Registrar paciente de urgencia (bono) | 15 | Manejar registros (editar o eliminar) |
| 8 | Asignar paciente a un médico | 0 | Salir |

### Flujo típico de una visita

1. Registre al paciente (1) y al doctor (2).
2. El paciente hace check-in (5) y se añade a la fila de espera (6). Si es una emergencia, se registra en urgencias (7) con una prioridad del **1 al 5**: cuanto más grande sea el número, más urgente es (ver la escala de prioridad).
3. Asigne un paciente al doctor (8). El sistema atiende primero a los de urgencia y después a la fila en orden FIFO.
4. Al terminar, registre la visita (9). La visita pasa al historial del paciente (10) y el doctor queda disponible otra vez.

### Escala de prioridad de urgencias (bono)

El grado de urgencia depende de cómo se califique la emergencia. Un número mayor se atiende primero, y el sistema solo acepta valores del 1 al 5.

| Prioridad | Significado | Ejemplo |
|---|---|---|
| 5 | Crítica | Trauma ocular, quemadura química |
| 4 | Muy urgente | Pérdida súbita de visión, desprendimiento de retina |
| 3 | Urgente | Dolor ocular fuerte, glaucoma agudo |
| 2 | Moderada | Infección o inflamación con molestia |
| 1 | Leve | Irritación o molestia menor |

### Ejemplo de ejecución

```
===================================
        MEDICAL OFFICE SYSTEM
=====================================
...
Select an option:
1
Enter patient ID:
101
Enter patient name:
Maria Rivera
Patient registered successfully.
...
Select an option:
12
Emergency waiting list:
102 - Juan Perez | Priority: 3
Appointed waiting list:
101 - Maria Rivera
...
Select an option:
8
Enter doctor ID:
201
Juan Perez assigned to Dr. Luis Torres
```

### Resultados de las pruebas

Probamos el programa de principio a fin con varios pacientes, doctores y personal. Comprobamos lo siguiente:

- La fila regular se atiende en orden FIFO y los pacientes de urgencia pasan primero. Por ejemplo, con prioridades 3, 5, 3 y 3, el orden fue el de prioridad 5 y luego los tres de prioridad 3 en el orden en que llegaron.
- Las visitas registradas aparecen en el historial en el orden en que ocurrieron, y la opción 14 muestra las citas de hoy ordenadas por hora y la última visita completada.
- Los casos extremos se manejan con un mensaje en vez de un error: estructuras vacías ("No patients waiting.", "No appointments for today."), IDs que no existen, IDs duplicados, prioridades fuera de 1 a 5, fechas en el pasado y conflictos de horario.

### Formatos de entrada

- **Fecha:** `YYYY-MM-DD` (por ejemplo, `2026-11-30`). **Hora:** `HH:MM` en formato de 24 horas (por ejemplo, `14:30`).
- Los IDs deben ser números enteros positivos y no se pueden repetir.
- No se pueden sacar citas en una fecha u hora que ya pasó, ni dos citas a la misma hora para el mismo doctor o paciente.

## 5. Configuración

El proyecto **no necesita** variables de ambiente, archivos de configuración ni scripts adicionales. Tenga en cuenta lo siguiente:

- Los datos se guardan solo en memoria mientras el programa está abierto. Al salir (opción 0), todo se borra.
- Las opciones de citas de hoy (14) y de sacar cita (3) usan la fecha y hora del computador, así que el reloj del sistema debe estar correcto.

## 6. Autores y agradecimientos

- **Fe Díaz-López**
- **Yaret H. Figueroa-Cruz**
- **Yadiel J. Soto-Pérez**

El proyecto usa solo la biblioteca estándar de Java (`java.util` y `java.time`). No usa librerías de terceros.

Se preparó para el curso CIIC4020 (Estructuras de Datos) de la Universidad de Puerto Rico, Recinto de Mayagüez.
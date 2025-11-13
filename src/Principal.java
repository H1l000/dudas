import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Principal {
    public static void main(String[] args) {

        try {
            menu();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static List<Trabajador> trabajadores = new ArrayList<>();
    static List<String> Lectura = new ArrayList<>();

    public static void menu() throws IOException {
        String linea;
        String opcion;
        int opcion2;
        opcion = Utils.validaString("""
                A. AUXILIARES DE ADMINISTRACIÓN
                D. DOCENTES
                L. LIMPIADORES
                """);
        if (opcion.equalsIgnoreCase("a")) {
            Lectura = null;
            try (BufferedReader br = new BufferedReader(new FileReader("auxiliares.txt"))) {
                while ((linea = br.readLine()) != null) {
                    Lectura.add(linea);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

            for (String s : Lectura) {
                String[] lectura = s.split(";");
                String dni = lectura[0];
                String nombre = lectura[1];
                String apellidos = lectura[2];
                LocalDate fechaNac = LocalDate.parse(lectura[3]);
                double salario = Double.parseDouble(lectura[4]);
                String sexo = lectura[5];
                int anyos_exp = Integer.parseInt(lectura[6]);
                Estado estado = null;
                if (lectura[7].equalsIgnoreCase("I")) {
                    estado = Estado.Interino;
                } else if (lectura[7].equalsIgnoreCase("F")) {
                    estado = Estado.Funcionario;
                } else if (lectura[7].equalsIgnoreCase("P")) {
                    estado = Estado.Practicas;
                } else {
                    throw new IOException("Error leyendo el estado del trabajdor");
                }
                int horas = Integer.parseInt(lectura[8]);


                trabajadores.add(new AuxiliarAdmin(dni, nombre, apellidos, fechaNac, salario, sexo,
                        anyos_exp, estado, horas));
            }
            do {
                opcion2 = Utils.validaInt("""
                        ELIJA UN CAMPO SOBRE EL QUE ORDENAR
                        1. Años de experiencia
                        2. Estado
                        3. Horas trabajadas
                        """);

            } while (opcion2 < 1 || opcion2 > 3);
            elComparadorAuxAdmin(opcion2);



        } else if  (opcion.equalsIgnoreCase("d")) {
            Lectura = null;
            try (BufferedReader br = new BufferedReader(new FileReader("docentes.txt"))) {
                while ((linea = br.readLine()) != null) {
                    Lectura.add(linea);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            for (String s : Lectura) {
                String[] lectura = s.split(";");
                String dni = lectura[0];
                String nombre = lectura[1];
                String apellidos = lectura[2];
                LocalDate fechaNac = LocalDate.parse(lectura[3]);
                double salario = Double.parseDouble(lectura[4]);
                String sexo = lectura[5];
                int anyos_exp = Integer.parseInt(lectura[6]);
                Estado estado = null;
                if (lectura[7].equalsIgnoreCase("I")) {
                    estado = Estado.Interino;
                } else if (lectura[7].equalsIgnoreCase("F")) {
                    estado = Estado.Funcionario;
                } else if (lectura[7].equalsIgnoreCase("P")) {
                    estado = Estado.Practicas;
                } else {
                    throw new IOException("Error leyendo el estado del auxiliar");
                }
                Departamento departamento = null;
                if (lectura[8].equalsIgnoreCase("Sociales")) {
                    departamento = Departamento.Sociales;
                } else if (lectura[8].equalsIgnoreCase("Informatica")) {
                    departamento = Departamento.Informatica;
                } else if (lectura[8].equalsIgnoreCase("Humanidades")) {
                    departamento = Departamento.Humanidades;
                }else if (lectura[8].equalsIgnoreCase("Matematicas")) {
                    departamento = Departamento.Matematicas;
                }else {
                    throw new IOException("Error leyendo el departamento del docente");
                }
                trabajadores.add(new Docente(dni,nombre,apellidos,fechaNac,salario, sexo, anyos_exp, estado,departamento));
            }
            int opcionDocentes;
            do {
                opcionDocentes = Utils.validaInt("""
                        ELIJA UN CAMPO SOBRE EL QUE ORDENAR
                        1. Años de experiencia
                        2. Estado
                        3. Departamento
                        """);

            } while (opcionDocentes < 1 || opcionDocentes > 3);
            elComparadorDocente(opcionDocentes);

        }
        else if (opcion.equalsIgnoreCase("l")){//Faltaria el caso de la l

        }
    }


    //++++++++++++++++++  MÉTODOS CASO A -> Auxiliares de administracion +++++++++++++++++++*/
    static void elComparadorAuxAdmin(int opc) {
        Comparator<AuxiliarAdmin> comparador = null;

        if (opc == 1) {
            comparador = Comparator.comparing(AuxiliarAdmin::getAnyosExp);
        } else if (opc == 2) {
            comparador = Comparator.comparing(AuxiliarAdmin::getEstado);
        } else if (opc == 3) {
            comparador = Comparator.comparing(AuxiliarAdmin::getHorasTrabajo);
        }

        procesaOrdenacion(comparador);
    }
    static void procesaOrdenacion(Comparator<Trabajador> comparator) {// Por qué no puedo poner <AuxAdmin> sin que salten errores ?
        int eleccion;
        do{
        eleccion=Utils.validaInt("¿Quieres ordenarlo ascendentemente (1) o descendentemente (2)?");
        }while(eleccion<1 || eleccion>2);

        if (eleccion== 1) trabajadores.sort(comparator);
        else trabajadores.sort(comparator.reversed());

        trabajadores.forEach(System.out::println);
    }

    //++++++++++++++++++  MÉTODOS CASO D -> Docentes  +++++++++++++++++++*/

    static void elComparadorDocente(int opc){
        Comparator<Docente> comparador = null;

        if (opc == 1) {
            comparador = Comparator.comparing(Docente::getAnyosExp);
        } else if (opc == 2) {
            comparador = Comparator.comparing(Docente::getEstado);
        } else if (opc == 3) {
            comparador = Comparator.comparing(Docente::getDepartamento);
        }

        procesaOrdenacionD(comparador);
    }
    static void procesaOrdenacionD(Comparator<Trabajador> comparator) {
        int eleccion;
        do{
            eleccion=Utils.validaInt("¿Quieres ordenarlo ascendentemente (1) o descendentemente (2)?");
        }while(eleccion<1 || eleccion>2);

        if (eleccion== 1) trabajadores.sort(comparator);
        else trabajadores.sort(comparator.reversed());

        trabajadores.forEach(System.out::println);
    }
}
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

public class Trabajador {
    private String nif;
    private String nombre;
    private LocalDate fechaNacimiento;
    private double salario;
    private String sexo;


    public Trabajador(String nif, String nombre,
                      LocalDate fechaNacimiento,
                      double salario, String sexo) {
        this.nif = nif;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.salario = salario;
        this.sexo = sexo;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate lc){
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        sdf.format(new Date(lc.getDayOfYear()+lc.getMonthValue()+lc.getYear()));
        //como terminar
    }
    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = String.valueOf(sexo);
    }

    @Override
    public String toString() {
        return "Trabajador{" +
                "nif='" + nif + '\'' +
                ", nombre='" + nombre + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", salario=" + salario +
                ", sexo='" + sexo + '\'' +
                '}';
    }
}

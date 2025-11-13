import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

public class AuxiliarAdmin extends Trabajador {
    private int AnyosExp;
    private Estado estado;
    private int HorasTrabajo;

    public AuxiliarAdmin(String nif, String nombre, String apellidos, LocalDate fechaNacimiento,
                         double salario, String sexo, int anyosExp, Estado estado, int horasTrabajo) {

        super(nif, nombre, fechaNacimiento, salario, sexo);
        this.AnyosExp = anyosExp;
        this.estado = estado;
        this.HorasTrabajo = horasTrabajo;


    }


    public int getAnyosExp() {
        return AnyosExp;
    }

    public void setAnyosExp(int anyosExp) {
        AnyosExp = anyosExp;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public int getHorasTrabajo() {
        return HorasTrabajo;
    }

    public void setHorasTrabajo(int horasTrabajo) {
        HorasTrabajo = horasTrabajo;
    }

}

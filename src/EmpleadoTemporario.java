import java.time.LocalDate;

public class EmpleadoTemporario extends Empleado  {
    private LocalDate fechaDeInicioDeDesignacion;
    private int  cantidadDeHorasExtras;

    public EmpleadoTemporario(LocalDate fechaDeInicioDeDesignacion, int cantidadDeHorasExtras , String nombre ,String direccion , String estadoCivil ,LocalDate fechaDeNacimiento,Double sueldoBasico,int edad) {
        super(nombre ,direccion , estadoCivil ,fechaDeNacimiento,sueldoBasico, edad);
        this.fechaDeInicioDeDesignacion = fechaDeInicioDeDesignacion;
        this.cantidadDeHorasExtras = cantidadDeHorasExtras;

    }



    public double SueldoBruto() {
        return super.sueldoBruto()  * this.cantidadDeHorasExtras * 0.40;
    }
    public double retencionesDeAportesJubilatorios(){
        return super.retencionesDeAportesJubilatorios() * 0.10 + 5  * this.cantidadDeHorasExtras;
    }
    public double retencionesDeObraSocial(){
        return super.retencionesDeObraSocial() * 0.10 + this.esMayorDe50();

    }
    public double esMayorDe50() {
        if (this.getEdad() > 50) {
            return 25;
        }else{
            return 0 ;
        }

    }
}

import java.time.LocalDate;

public class EmpleadoContratado extends Empleado {
    private double nroContrato;
    private String medioDePago;

    public  EmpleadoContratado(double nroContrato , String medioDePago , String nombre, String direccion, String estadoCivil, LocalDate fechaDeNacimiento, Double sueldoBasico, int edad) {
        super(nombre, direccion, estadoCivil, fechaDeNacimiento, sueldoBasico,  edad);
        this.nroContrato = nroContrato;
        this.medioDePago = medioDePago;
    }
    public double retenciones() {
        return super.retenciones() -  retencionesDeGastosAdministrativos() ;
    }
    public double retencionesDeGastosAdministrativos() {
            return 50;
    }


}

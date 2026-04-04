import java.time.LocalDate;

public  abstract class EmpleadoPermanente extends Empleado {
    private int antiguedad;
    private int cantHijos;

    public  EmpleadoPermanente(int antiguedad, int cantHijos , String nombre ,String direccion , String estadoCivil ,LocalDate fechaDeNacimiento,Double sueldoBasico,int edad ){
        super(nombre , direccion , estadoCivil , fechaDeNacimiento, sueldoBasico, edad );
        this.antiguedad = antiguedad;
        this.cantHijos = cantHijos;

    }
    public double sueldoBruto(){
        return super.sueldoBruto()  + this.salarioFamiliar();
    }
    public  double salarioFamiliar(){
        return this.asignacionPorHijo() + this.asignacionPorAntiguedad() + this.asignacionPorConyuge();
    }
    public double asignacionPorAntiguedad(){
        return antiguedad * 50;
    }
    public double asignacionPorConyuge() {
        if ("casado".equalsIgnoreCase(this.getEstadoCivil())){
            return 100;
        }else{
            return 0 ;
         }
    }
    public double asignacionPorHijo(){
        return sueldoBruto() * 150;
    }
    public double retencionesDeObraSocial(){
        return this.sueldoBruto() * 0.10 + cantHijos * 0.20 ;
    }



    public double retencionesDeAportesJubilatorios(){
        return this.sueldoBruto()* 0.15;
    }






}

import java.time.LocalDate;

public  class Empleado {
    private String nombre;
    private String direccion;
    private String estadoCivil;
    private LocalDate fechaDeNacimiento;
    private Double sueldoBasico;
    private int edad;

    public Empleado(String nombre, String direccion, String estadoCivil, LocalDate fechaDeNacimiento, Double sueldoBasico, int edad) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.estadoCivil = estadoCivil;
        this.fechaDeNacimiento = fechaDeNacimiento;
        this.sueldoBasico = sueldoBasico;
        this.edad = edad;

    }

    public double getSueldoBasico() {
        return sueldoBasico;
    }

    public int getEdad() {
        return edad;
    }

    public void setSueldoBasico(double sueldoBasico) {
        this.sueldoBasico = sueldoBasico;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }


    public double sueldoNeto() {
        return this.sueldoBruto() - this.retenciones();
    }

    public double sueldoBruto() {
        return this.getSueldoBasico();
    }

    public double retenciones() {
        return this.retencionesDeAportesJubilatorios() -
                this.retencionesDeObraSocial();
    }

    public double retencionesDeAportesJubilatorios() {
        return this.sueldoBruto();
    }

    public double retencionesDeObraSocial() {
        return this.sueldoBruto();
    }
}


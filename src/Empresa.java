import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Empresa {
    private String nombre ;
    private int cuit ;
    private List<Empleado> empleados;
    private List <ReciboDeHaber> reciboDeHaberes;

    public Empresa(String nombre, int cuit) {
        this.nombre = nombre;
        this.cuit = cuit;
        this.empleados = new ArrayList();
        this.reciboDeHaberes = new ArrayList();
    }

    public void contratarEmpleado(Empleado empleado){
        this.empleados.add(empleado);
    }
    public void despedirEmpleado(Empleado empleado){
        this.empleados.remove(empleado);
    }
    public double totalRetenciones(Empleado empleado){
        return empleados.stream()
                .mapToDouble(e->e.retenciones())
                .sum();
    }
    public double totalSueldosNetos(){
        return empleados.stream()
                .mapToDouble(e->e.sueldoNeto())
                .sum();
    }
    public double totalSueldosBrutos(){
        return empleados.stream()
                .mapToDouble(e->e.sueldoBruto())
                .sum();
    }


}

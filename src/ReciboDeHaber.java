import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReciboDeHaber {
    private String nombreEmpleado;
    private String direccionEmpleado;
    private LocalDate fechaDeEmision;
    private Double sueldoBruto;
    private Double sueldoNeto;
    private List<Concepto> desgloceDeconceptos;

    public ReciboDeHaber(String nombreEmpleado,String direccionEmpleado, LocalDate fechaDeEmision,double sueldoBruto,double sueldoNeto) {
        this.nombreEmpleado = nombreEmpleado;
        this.direccionEmpleado = direccionEmpleado;
        this.fechaDeEmision = fechaDeEmision;
        this.sueldoBruto = sueldoBruto;
        this.sueldoNeto = sueldoNeto;
        this.desgloceDeconceptos = new ArrayList<>();
    }
    public void agregarConcepto(Concepto concepto){
        desgloceDeconceptos.add(concepto);
    }
    public void eliminarConcepto(Concepto concepto){
        desgloceDeconceptos.remove(concepto);
    }




}


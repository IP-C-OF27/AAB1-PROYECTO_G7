import java.util.Scanner;

/**
 *
 * @author Kenny Gualán, Santiago Sanchez, Tamara Fernández
 */
public class PlanificacionAhorro {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        
        double metaAhorro, ingreso, ingresosTotales, gasto, gastosTotales, 
                gAlimentacion, gTransporte, gEducacion,gOtros,porcentaje,
                ahorroDisponible;
        int i;
        char respuesta;
        boolean valid,movimiento;
        valid = false;
        i=0;
        while (valid = false ){
            System.out.println("Establezca su meta de Ahorro mensual: ");
            metaAhorro = tcl.nextDouble();
            if (metaAhorro > 0)
                valid = true;
            else {
                System.out.println("RESPUESTA NO VÁLIDA");
            }                
        }
        while (valid = true){
            ingreso = 0;
            gasto = 0;
            System.out.println("Desea registrar ingresos o gastos? (I/G): ");
            respuesta = tcl.next().charAt(0);
                    
        }
            
        
    }
}

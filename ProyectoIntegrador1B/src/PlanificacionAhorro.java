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
        int cont;
        char respuesta;
        boolean valid,movimiento;
        valid = false;
        cont = 0;
        ingresosTotales = 0;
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
            
            if (respuesta == 'i' || respuesta == 'I') {
                System.out.print("Ingrese dinero recibido: $");
                ingreso = tcl.nextDouble();
                if (ingreso > 0) {
                    cont++;
                    ingresosTotales += ingreso;
                }
            }
            else {
                if (respuesta == 'g' || respuesta == 'G') {
                    
                    int seleccion;
                    
                    System.out.println("Seleccione la categoria de gastos:"
                            + "\n\t1. Alimentacion\n\t2. Transporte"
                            + "\n\t3. Educacion\n\t4. Otros Gastos");
                    seleccion = tcl.nextInt();
                    if (seleccion == 1 || seleccion == 2 || seleccion == 3 || 
                            seleccion == 4) {
                        System.out.print("Ingrese dinero utilizado: ");
                    }
                }
            }        
        }
            
        
    }
}

import java.util.Scanner;

/**
 *
 * @author Kenny Gualán, Santiago Sanchez, Tamara Fernández
 */

public class PlanificacionAhorro {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        
        double metaAhorro, ingreso, ingresosTotales, gasto, gastosTotales, 
                gAlimentacion, gTransporte, gEducacion, gOtros, 
                ahorroDisponible, balance, porcentaje, diferencia, 
                mensajeMotivacion;
        int cont, seleccion;
        char respuesta;
        boolean valid, movimiento;
        
        valid = false;
        cont = 0;
        ingresosTotales = 0;
        gastosTotales = 0;
        gAlimentacion = 0;
        gTransporte = 0;
        gEducacion = 0;
        gOtros = 0;
        metaAhorro = 0;
        porcentaje = 0;
        
        while (valid == false ) {
            System.out.print("Establezca su meta de Ahorro mensual: $");
            metaAhorro = tcl.nextDouble();
            
            if (metaAhorro > 0)
                valid = true;
            else 
                System.out.println("RESPUESTA NO VALIDA");                
        }
        while (valid == true) {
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
                    System.out.println("Seleccione la categoria de gastos:"
                            + "\n\t1. Alimentacion\n\t2. Transporte"
                            + "\n\t3. Educacion\n\t4. Otros Gastos");
                    seleccion = tcl.nextInt();
                    
                    if (seleccion == 1 || seleccion == 2 || seleccion == 3 || 
                            seleccion == 4) {
                        System.out.print("Ingrese dinero utilizado: $");
                        gasto = tcl.nextDouble();
                    }
                    switch (seleccion) {
                        case 1:
                            if (gasto > 0) {
                                cont++;
                                gAlimentacion += gasto;
                            }
                            break;
                        case 2:
                            if (gasto > 0) {
                                cont++;
                                gTransporte += gasto;
                            }
                            break;
                        case 3:
                            if (gasto > 0) {
                                cont++;
                                gEducacion += gasto;  
                            }
                            break;
                        case 4:
                            if (gasto > 0) {
                                cont++;
                                gOtros += gasto;
                            }
                            break;
                        default:
                            System.out.println("Opcion no valida");
                    }
                    gastosTotales = gAlimentacion + gTransporte + gEducacion + 
                            gOtros;
                }
                else 
                    System.out.println("Respuesta no valida");
            }                
            if (ingreso > 0 || gasto > 0) {
                System.out.println("\nIngresos hasta el momento: "+ 
                        ingresosTotales);
                System.out.println("Gastos hasta el momento: "+ gastosTotales);
                System.out.println("\n---------------------------------------"
                        + "------------------------------");
                
                mensajeMotivacion = metaAhorro - (ingresosTotales - 
                        gastosTotales);
                if (mensajeMotivacion == 0)
                    System.out.println("Haz alcanzado tu meta de ahorro! Aun "
                            + "asi, sigue ahorrando.");
                else {
                    if (mensajeMotivacion < 0) {
                        mensajeMotivacion *= (-1);
                        System.out.println("Wow! Superaste tu meta de ahorro "
                                + "por $" + mensajeMotivacion); 
                    }
                    else
                        System.out.println("Te faltan $" + mensajeMotivacion + 
                                " para llegar a tu meta de ahorro. Pronto lo "
                                        + "lograras!");
                }
                System.out.println("-------------------------------------------"
                        + "--------------------------\n");
            }
                    
            movimiento = false;
            while (movimiento == false) {
                System.out.println("Desea registrar otro movimiento? (S/N)");
                respuesta = tcl.next().charAt(0);
                    
                if (respuesta == 's'|| respuesta == 'S') {
                    valid = true;
                    movimiento = true;
                }
                else {
                    if (respuesta == 'n'|| respuesta == 'N') {
                        valid = false;
                        movimiento = true;
                    }
                    else 
                        System.out.println("Respuesta no valida");
                }
            }
        }
        if (cont > 0) {
            balance = ingresosTotales - gastosTotales;
            if (balance >= 0) 
                ahorroDisponible = balance;
            else
                ahorroDisponible = 0;
            
            if (ingresosTotales > 0)
                porcentaje = (gastosTotales / ingresosTotales) * 100;
            
            diferencia = ahorroDisponible - metaAhorro;
            System.out.println("----------- Resumen de Planificacion de "
                    + "ahorro -----------");
            
            if (ingresosTotales <= 0)
               System.out.println("\nNOTA: NO SE HAN REGISTRADO VALORES DE "
                       + "INGRESOS ECONÓMICOS.");
            
            System.out.println("Movimientos Economicos Realizados: "+ cont);
            System.out.println("\nTotal de Ingresos:                    $" +
                    ingresosTotales);
            System.out.println("Total de Gastos:                      $" + 
                    gastosTotales);
            System.out.println("\nTotal de gastos por categoria");
            System.out.println("- Alimentacion:  $"+ gAlimentacion);
            System.out.println("- Transporte:    $"+ gTransporte);
            System.out.println("- Educacion:     $" + gEducacion);
            System.out.println("- Otros:         $"+ gOtros);
            System.out.println("\nBalance Economico final:              $"+ 
                    balance);
            
            if (ingresosTotales > 0) 
                System.out.printf("\nPorcentaje de ingresos utilizado en "
                        + "gastos:    %.2f%%\n", porcentaje);
        
            System.out.println("Dinero disponible para el ahorro:            "
                    + "   $" + ahorroDisponible);
            System.out.println("\nDiferencia entre el ahorro disponible y la "
                    + "meta establecida: " + diferencia);
            
            if (ahorroDisponible >= metaAhorro) 
                System.out.println("Meta alcanzada!");
            else
                System.out.println("Meta no alcanzada");
        }
        else 
            System.out.println("FIN DEL PROGRAMA: No se han realizado "
                    + "movimientos economicos.");        
    }
}
/**Evidencia de run:
 *run:
Establezca su meta de Ahorro mensual: $50
Desea registrar ingresos o gastos? (I/G): 
i
Ingrese dinero recibido: $100

Ingresos hasta el momento: 100.0
Gastos hasta el momento: 0.0

---------------------------------------------------------------------
Wow! Superaste tu meta de ahorro por $50.0
---------------------------------------------------------------------

Desea registrar otro movimiento? (S/N)
s
Desea registrar ingresos o gastos? (I/G): 
g
Seleccione la categoria de gastos:
	1. Alimentacion
	2. Transporte
	3. Educacion
	4. Otros Gastos
2
Ingrese dinero utilizado: $15

Ingresos hasta el momento: 100.0
Gastos hasta el momento: 15.0

---------------------------------------------------------------------
Wow! Superaste tu meta de ahorro por $35.0
---------------------------------------------------------------------

Desea registrar otro movimiento? (S/N)
n
----------- Resumen de Planificacion de ahorro -----------
Movimientos Economicos Realizados: 2

Total de Ingresos:                    $100.0
Total de Gastos:                      $15.0

Total de gastos por categoria
- Alimentacion:  $0.0
- Transporte:    $15.0
- Educacion:     $0.0
- Otros:         $0.0

Balance Economico final:              $85.0

Porcentaje de ingresos utilizado en gastos:    15,00%
Dinero disponible para el ahorro:               $85.0

Diferencia entre el ahorro disponible y la meta establecida: 35.0
Meta alcanzada!
BUILD SUCCESSFUL (total time: 3 minutes 23 seconds)
 */
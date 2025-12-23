import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args){

        //VARIABLES
        var menuPrincipal = new InterfazUsuario();
        var consulta = new ConsultarMoneda();
        Scanner sc = new Scanner(System.in);
        double cantidad = 0;
        int opcionMenu = 0;

        //EMPEZANDO PROGRAMA
        while (opcionMenu != 7){
            String monedaBase = null;
            String monedaObjetivo = null;
            menuPrincipal.IniciarMenu();

            try{
                opcionMenu = sc.nextInt();
                switch (opcionMenu){
                    //ARS ➔ USD
                    case 1:
                        monedaBase = "ARS";
                        monedaObjetivo = "USD";
                        break;

                    //USD ➔ ARS
                    case 2:
                        monedaBase = "USD";
                        monedaObjetivo = "ARS";
                        break;

                    //BRL ➔ USD
                    case 3:
                        monedaBase = "BRL";
                        monedaObjetivo = "USD";
                        break;

                    //USD ➔ BRL
                    case 4:
                        monedaBase = "USD";
                        monedaObjetivo = "BRL";
                        break;

                    //CLP ➔ USD
                    case 5:
                        monedaBase = "CLP";
                        monedaObjetivo = "USD";
                        break;

                    //USD ➔ CLP
                    case 6:
                        monedaBase = "USD";
                        monedaObjetivo = "CLP";
                        break;

                    //SALIR
                    case 7:
                        System.out.println("SALIENDO");
                        opcionMenu = 7;
                        break;

                    default:
                        System.out.println("OPCION NO VALIDA");
                }
            }catch (InputMismatchException e){
                System.out.println("ERROR: INGRESA SOLO NUMEROS, NO LETRAS");
                sc.next();
            }

            if (monedaBase != null && monedaObjetivo != null){
                try {
                    System.out.println("INGRESE LA CANTIDAD A CONVERTIR DE " + monedaBase + " A " + monedaObjetivo);
                    cantidad = sc.nextDouble();

                    ResultadoConversion resultadoConversion = consulta.convertir(monedaBase, monedaObjetivo, cantidad);

                    System.out.println("--------CONVERSION REALIZADA--------\n");
                    System.out.println("$ " + cantidad + " [" + monedaBase + "]  ──➜   $ " +  resultadoConversion.conversion_result() + " [" + monedaObjetivo + "]");
                    System.out.println("\n-----------------------------------\n");

                }catch (InputMismatchException e){
                    System.out.println("ERROR: INGRESA SOLO NUMEROS, NO LETRAS");
                    sc.next();
                }catch (Exception e){
                    System.out.println("OCURRIO UN PROBLEMA INESPERADO");
                }
            }
        }
        System.out.println("'PROGRAMA FINALIZADO'");
    }
}
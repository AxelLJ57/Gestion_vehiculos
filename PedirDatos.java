import java.util.Scanner;
public class PedirDatos {

    private final Scanner sc;

    public PedirDatos(){
        this.sc=new Scanner(System.in);
    }

    public PedirDatos (Scanner sc){
        this.sc= sc;
    }
    //Metodo para textos o cadenas
    public String pedirCadena(String mensaje){
        while(true){
            System.out.println(mensaje+": ");
            String cadenaTemporal = sc.nextLine().trim();
            if(!cadenaTemporal.isEmpty()){
                return cadenaTemporal;
            }
            System.out.println("Error el campo no puede estar vacío");
        }
    }

    //Método para números enteros
    public int pedirEntero(String mensaje){
        return pedirEntero(mensaje, 1, Integer.MAX_VALUE);
    }

    public int pedirEntero(String mensaje, int min, int max){
        while (true) {
            System.out.println(mensaje+": ");
            try{
                int numeroTemporal = Integer.parseInt(sc.nextLine().trim());
                if (numeroTemporal >= min && numeroTemporal <= max){
                    return numeroTemporal;
                }
                System.out.println("Error el numero deve estar entre "+min+ " y "+max);
            } catch (NumberFormatException e){
                System.out.println("Entrada invalida, por favor ingrese un numero entero");
            }
        }
    }
    //Método para números decimales
    public double pedirDecimal(String mensaje){
        return pedirDecimal(mensaje, 0.01, Double.MAX_VALUE);
    }
    public double pedirDecimal(String mensaje, double min, double max){
        while (true) {
            System.out.println(mensaje+": ");
            try{
                double numeroTemporal = Double.parseDouble(sc.nextLine().trim().replace(",",":"));
                if (numeroTemporal >= min && numeroTemporal <= max){
                    return numeroTemporal;
                }
                System.out.println("Error: el numero debe estar entre "+min+" y "+max);
            } catch (NumberFormatException e){
                System.out.println("Entrada invalida, por favor ingresa un numero");
            }
        }
    }
    //Para pedir datos booleanos
     public boolean pedirBooleano(String mensaje) {
        while (true) {
            System.out.println(mensaje + " (s/n): ");
            String input = sc.nextLine().trim().toLowerCase();
            if (input.equals("s"))
                return true;
            if (input.equals("n"))
                return false;
            System.out.println("Error: responde 's' o 'n'");
        }
    }
    //Para pedir caracteres
     public char pedirCaracter(String mensaje) {
        while (true) {
            System.out.println(mensaje + ": ");
            String input = sc.nextLine().trim();
            if (input.length() == 1)
                return input.charAt(0);
            System.out.println("Error: ingresa un solo carácter");
        }
    }

}
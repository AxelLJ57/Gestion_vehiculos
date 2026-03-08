public class Main {
    public static void main(String[] args) {
       PedirDatos pd = new PedirDatos(); 

       int menu;
       do {
       menu = pd.pedirEntero("Ingrese una opcion 1-crear auto 2-crear camion, 3 mostrar total de vehiculos, 4 salir", 1, 4);
       switch (menu) {
        case 1:
            System.out.println("-----Crear auto-----");
                
                String marcaAuto =pd.pedirCadena("Ingrese la marca del auto");
                String modeloAuto = pd.pedirCadena("Ingrese el modelo del auto");
                int anioAuto = pd.pedirEntero("Ingrese el año del auto", 1, 2026);
                double precioAuto = pd.pedirDecimal("Ingrese el precio del auto");
                int puertasAutp = pd.pedirEntero("Ingrese el total de puertas del auto");
                String combustibleAuto = pd.pedirCadena("Ingrese el tipo de combustible del auto");
                Auto auto1 = new Auto(marcaAuto, modeloAuto, anioAuto, precioAuto, puertasAutp, combustibleAuto);
                auto1.mostrarInfo();
                auto1.tocarClaxon();
                auto1.mostrarPuertas();
                Vehiculo.totalVehiculos++;
            break;

        case 2:
             String marcaCamion =pd.pedirCadena("Ingrese la marca del camion");
                String modeloCamion = pd.pedirCadena("Ingrese el modelo del camion");
                int anioCamion = pd.pedirEntero("Ingrese el año del camion", 1, 2026);
                double precioCamion = pd.pedirDecimal("Ingrese el precio del camion");
                int capacidadCamion = pd.pedirEntero("Ingrese la capacidad de carga maxima del camion");
                int ejesCamion = pd.pedirEntero("Ingrese el total de ejes del camion");
                Camion camion1 = new Camion(marcaCamion, modeloCamion, anioCamion, precioCamion, capacidadCamion, ejesCamion);
                camion1.mostrarInfo();
                camion1.cargarMercancia();
                camion1.mostrarCapacidad();
                Vehiculo.totalVehiculos++;
                break;

        case 3:
            System.out.println("Total de vehiculos"+Vehiculo.totalVehiculos);
            break;

        case 4:
            System.out.println("Saliendo...");
            break;

        default:
            break;
       }
    } while (menu!=4);
    }
}

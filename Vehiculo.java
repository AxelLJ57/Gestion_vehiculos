public class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;
    private double precio;
    static int totalVehiculos;

    public Vehiculo(){}

    public Vehiculo(String marca, String modelo, int anio, double precio){
        this.marca=marca;
        this.modelo=modelo;
        this.anio=anio;
        this.precio=precio;
        this.totalVehiculos=totalVehiculos;
    }
     
    //Métodos
    public void mostrarInfo(){
        System.out.println("Marca: "+marca);
        System.out.println("Modelo: "+modelo);
        System.out.println("Anio de lanzamiento: "+anio);
        System.out.println("Precio: "+precio);
    }
    public void encender(){
        System.out.println("El vehiculo "+marca+" ha sido encendido");
    }
    public void aplicarDescuento(){
        System.out.println((precio-(precio*0.10)));
    }

    //Setters
    public void setmarca(String marca){
        this.marca=marca;
    }
    public void setmodelo(String modelo){
        this.modelo=modelo;
    }
    public void setanio(int anio){
        this.anio=anio;
    }
    public void setprecio(double precio){
        this.precio=precio;
    }

}

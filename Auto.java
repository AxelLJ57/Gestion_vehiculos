public class Auto extends Vehiculo{
    protected int numeroPuertas=0;
    protected String tipoCombustible;

    public Auto(){}
    
    public Auto(String marca, String modelo, int anio, 
        double precio, int numeroPuertas, String tipoComustible){
        super(marca, modelo, anio, precio);
       
        this.numeroPuertas=numeroPuertas;
        this.tipoCombustible=tipoComustible;
    }


    
}


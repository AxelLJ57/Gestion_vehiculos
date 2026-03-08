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

    //Metodos
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Tipo de combustible "+tipoCombustible);
    }
    public void tocarClaxon(){
        System.out.println("El auto "+getMarca()+" toca el claxon");
    }

    public void mostrarPuertas(){
        System.out.println("Numero de puertas "+numeroPuertas);
    }

    
}


package Clases;


public class Lavadora extends Electrodomestico{
    private double carga;
    private final double cargaDefault = 5;
    
    public Lavadora(){
        super();
        this.carga = cargaDefault;
    }
    
     public Lavadora(double precioBase, double peso) {
        super(precioBase, peso);
        this.carga = cargaDefault;
    }

  public Lavadora(double precioBase, String color, char consumoEnergetico, double peso, double carga) {
        super(precioBase, color, consumoEnergetico, peso);
        this.carga = carga;
    }

    public double getCarga() {
        return carga;
    }

    public void setCarga(double carga) {
        this.carga = carga;
    }

    @Override
    public double precioFinal() {
        double precio = super.precioFinal();
        if (carga > 30) {
            precio += 50000;
        }
        return precio;
    }
}

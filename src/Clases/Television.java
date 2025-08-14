
package Clases;


public class Television extends Electrodomestico{
     private double resolucion;
     private boolean sintonizadorDigital;
     private final int valorDefaultPulgadas = 20;
     private final boolean valorDefaultSintetizador = false;
    
    public Television(){
         this.resolucion = valorDefaultPulgadas;
         this.sintonizadorDigital = valorDefaultSintetizador;
     }
     //Constructores
    public Television(double resolucion, boolean sintonizadorDigital) {
        this.resolucion = valorDefaultPulgadas;
        this.sintonizadorDigital = valorDefaultSintetizador;
    }

    public Television(double resolucion, boolean sintonizadorDigital, double precioBase, double peso) {
        super(precioBase, peso);
        this.resolucion = resolucion;
        this.sintonizadorDigital = sintonizadorDigital;
    }

    public Television(double resolucion, boolean sintonizadorDigital, double precioBase, String color, char consumoEnergetico, double peso) {
        super(precioBase, color, consumoEnergetico, peso);
        this.resolucion = resolucion;
        this.sintonizadorDigital = sintonizadorDigital;
    }
     //Set y get

    public double getResolucion() {
        return resolucion;
    }

    public void setResolucion(double resolucion) {
        this.resolucion = resolucion;
    }

    public boolean getSintonizadorDigital() {
        return sintonizadorDigital;
    }

    public void setSintonizadorDigital(boolean sintonizadorDigital) {
        this.sintonizadorDigital = sintonizadorDigital;
    }
    @Override
    public double precioFinal() {
        double precio = super.precioFinal();
        
        if (resolucion > 40) {
            precio += precioBase * 0.3;
        }
        
        if (sintonizadorDigital) {
            precio += 5000;
        }
        
        return precio;
    }     
}

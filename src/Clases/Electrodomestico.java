
package Clases;

public class Electrodomestico {
    //Atributos
    protected double precioBase;
    protected String color;
    protected char consumoEnergetico;
    protected double peso;
    protected String[]coloresDisponibles = {"Blanco", "Negro", "Rojo", "Azul", "Gris"};

    //Constructor full
    public Electrodomestico(double precioBase, String color, char consumoEnergetico, double peso) {
        this.precioBase = precioBase;
        this.color = color;
        this.consumoEnergetico = consumoEnergetico;
        this.peso = peso;
        
        
    }

    public Electrodomestico(double precioBase, double peso) {
        this.precioBase = 50000;
        this.peso = 5;
        this.color = "";
        this.consumoEnergetico = 'F';
        
    }
     public Electrodomestico() {
        this.precioBase = 0;
        this.color = "";
        this.consumoEnergetico = 'F';
        this.peso = 0;
   
    }
    //Set y Get

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public char getConsumoEnergetico() {
        return consumoEnergetico;
    }

    public void setConsumoEnergetico(char consumoEnergetico) {
        this.consumoEnergetico = consumoEnergetico;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String[] getColoresDisponibles() {
        return coloresDisponibles;
    }

    public void setColoresDisponibles(String[] coloresDisponibles) {
        this.coloresDisponibles = coloresDisponibles;
    }
    //Métodos 
    public char comprobarConsumoEnergetico(char letra){
  
       if(letra >= 'A' || letra <= 'F') {
           return letra;
        
       }else
            
        return 'F';
    }
    public String comprobarColor(String color){
       for (int i = 0; i < coloresDisponibles.length; i++) {
            if(coloresDisponibles[i].equalsIgnoreCase(color)) {
                return coloresDisponibles[i];
            }
        }
        return "Blanco";
    }
   public double precioFinal(){
        int aumentoConsumo = 0;
        int aumentoPeso = 0;
        
        switch(Character.toUpperCase(consumoEnergetico)) {
            case 'A':
                aumentoConsumo = 100000;
                break;
                
            case 'B':
                aumentoConsumo = 80000;
                break;
                
            case 'C':
                aumentoConsumo = 60000;
                break;
                
            case 'D':
                aumentoConsumo = 50000;
                break;
                
            case 'E':
                aumentoConsumo = 30000;
                break;
            
            case 'F':
                aumentoConsumo = 10000;
        }
        
        if(peso >= 0 && peso <= 19) {
            aumentoPeso = 10000;
        } else if (peso >= 20 && peso <= 49){
            aumentoPeso = 50000;
        } else if (peso >= 50 && peso <= 79) {
            aumentoPeso = 80000;
        } else if (peso >= 80) {
            aumentoPeso = 100000;
        }
        return precioBase + aumentoConsumo + aumentoPeso;
    }
}

            
            


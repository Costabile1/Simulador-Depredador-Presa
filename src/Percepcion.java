
import java.lang.reflect.Array;

public class Percepcion {
    private double energia;
    private double distEnemigo;
    private double enemigoVisible;
    private double bordeCerca;
    private double libertadMovimiento;
    

    public Percepcion( double energia, double distEnemigo, double enemigoVisible, double bordeCerca, double libertadMovimiento) {
        this.energia = energia;
        this.distEnemigo = distEnemigo;
        this.enemigoVisible = enemigoVisible;
        this.bordeCerca = bordeCerca;
        this.libertadMovimiento = libertadMovimiento;
    }

    


    public double getEnemigoVisible() {
        return enemigoVisible;
    }

    public void setEnemigoVisible(double enemigoVisible) {
        this.enemigoVisible = enemigoVisible;
    }

    public Percepcion() {
    }

    public double getEnergia() {
        return energia;
    }

    public void setEnergia(double energia) {
        this.energia = energia;
    }

    public double getDistEnemigo() {
        return distEnemigo;
    }

    public void setDistEnemigo(double distEnemigo) {
        this.distEnemigo = distEnemigo;
    }

    public double getBordeCerca() {
        return bordeCerca;
    }

    public void setBordeCerca(double bordeCerca) {
        this.bordeCerca = bordeCerca;
    }

    public double getLibertadMovimiento() {
        return libertadMovimiento;
    }

    public void setLibertadMovimiento(double libertadMovimiento) {
        this.libertadMovimiento = libertadMovimiento;
    }

    public void setearPercepcion(double energia, double distEnemigo, double enemigoVisible ,double bordeCerca, double libertadMovimiento){
        setBordeCerca(bordeCerca);
        setDistEnemigo(distEnemigo);
        setEnemigoVisible(enemigoVisible);
        setEnergia(energia);
        setLibertadMovimiento(libertadMovimiento);
    }
    
    public double[] toArray(){
        double[] arr = {energia,distEnemigo,enemigoVisible,bordeCerca,libertadMovimiento};
        return arr;
    }
}


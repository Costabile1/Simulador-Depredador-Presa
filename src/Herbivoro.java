public class Herbivoro extends Organismo {

    public Herbivoro(int energia, Posicion posicion) {
        super(energia, posicion);
    }

    public Herbivoro() {
    }
    
    @Override
    public void percivir(Entorno entorno, AnalisisDatos datos, Percepcion percepcion){
        if(vivo){
            Posicion depredadorPosicion = detectarPoscionDeDepredador(entorno);
            double distanciaDepredador;
            if(depredadorPosicion!=null){
                distanciaDepredador = distanciaManhattan(posicion, depredadorPosicion);
            }else{
                distanciaDepredador=1;
            }
            double distanciaBorde = distanciaBordeMasCercano(entorno);
            double movimientosDisponibles = movimientosDisponibles(entorno);
            int cantidadMovimeintosTotales=4;
            percepcion.setearPercepcion(energia,distanciaDepredador,(depredadorPosicion==null? 0:1), distanciaBorde,movimientosDisponibles/cantidadMovimeintosTotales);
        }
    }


    public double calcularRecompensa(Entorno entorno, Depredador depredador, AnalisisDatos datos){
        double res=0;
        if(vivo){
            res+=0.05;
            Posicion depredadorPosicion = detectarPoscionDeDepredador(entorno);
            
            if(depredadorPosicion!=null){
                res-=1;
                /* 
                int d = distanciaManhattan(posicion, depredadorPosicion);
                res+=d/10.0;
                */
            }
            if(!depredador.isVivo() && this.vivo){
                res+=3;
                datos.setWinsHerbivoro(datos.getWinsHerbivoro()+1);
            }
        }else{
            res=-3;
        }
        return res;
    }
    
}

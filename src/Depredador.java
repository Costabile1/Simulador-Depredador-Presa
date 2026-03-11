
public class Depredador extends Organismo{
    private Direccion direccion;

    public Depredador(int energia, Posicion posicion, Direccion direccion) {
        super(energia, posicion);
        this.direccion = direccion;
    }

    public Depredador() {
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public void comer(Organismo organismo,AnalisisDatos datos){
        this.setEnergia(this.energia+=15);
        organismo.morir(datos);
    }

    @Override
    public void percivir(Entorno entorno, AnalisisDatos datos,Percepcion percepcion){
        if(vivo){
            Posicion presaPosicion = presaEnVision(entorno);
            double distanciaPresa; 
            if(presaPosicion!=null){
                distanciaPresa = distanciaManhattan(posicion, presaPosicion);
            }else{
                distanciaPresa = 1;
            }
            double distanciaBorde = distanciaBordeMasCercano(entorno);
            double movimientosDisponibles = movimientosDisponibles(entorno);
            int cantidadMovimeintosTotales=4;
            percepcion.setearPercepcion(energia,distanciaPresa,(presaPosicion==null? 0:1), distanciaBorde,movimientosDisponibles/cantidadMovimeintosTotales);
        }
    }

    public double calcularRecompensa(Entorno entorno, Memoria memoria, int epoch){
        double res=0;
        if(vivo){
            res-=0.005;
            Posicion presaPosicion = presaEnVision(entorno);
            if(presaPosicion!=null){
                if(distanciaManhattan(posicion, presaPosicion)<memoria.getMejorDistancia()){
                    memoria.setMejorDistancia(distanciaManhattan(posicion, presaPosicion));
                    res+=0.05;
                } else{
                    res-=0.05;
                }
            }
        }else{
            res=-3;
        }
        return res;
    }

    


    public Posicion presaEnVision(Entorno entorno){
        int radio= (int) getAdn().getVision();
        int fx = 0, fy = 0; 
        int sx = 0, sy = 0; 
        int posx=getPosicion().getAncho(),posy=getPosicion().getAlto();
        switch (direccion) {
            case DERECHA -> { fx = 1; fy = 0; sx = 0; sy = 1; }
            case IZQUIERDA -> { fx = -1; fy = 0; sx = 0; sy = 1; }
            case ABAJO -> { fx = 0; fy = 1; sx = 1; sy = 0; }
            case ARRIBA -> { fx = 0; fy = -1; sx = 1; sy = 0; }
        }
        /* 
        for (int f = 1; f <= 3; f++) {          //delante
            for (int s = -1; s <= 1; s++) {     
                int x = posx + fx * f + sx * s;
                int y = posy + fy * f + sy * s;
                if(movimientoValidoEnX(x, entorno) && movimientoValidoEnX(y, entorno)){
                    if((entorno.getMapa()[x][y].getOcupante() instanceof Herbivoro && entorno.getMapa()[x][y].getOcupante().isVivo())){
                        return new Posicion(x, y);
                    }
                }
            }
        }
            */
        for (int dx = -radio; dx <= radio; dx++) {
            for (int dy = -radio; dy <= radio; dy++) {       //alrededor

                int x=posx+dx;
                int y=posy+dy;
                if (movimientoValidoEnX(x, entorno) && movimientoValidoEnY(y, entorno)){
                    if(entorno.getMapa()[x][y].getOcupante() instanceof Herbivoro && entorno.getMapa()[x][y].getOcupante().isVivo()){
                            return new Posicion(x, y);
                        }
                }

            }
        }
        return null;
    }

    public boolean  presaAlAlcanse(Posicion presaPosicion){
        int dx = Math.abs(presaPosicion.getAncho() - getPosicion().getAncho());
        int dy = Math.abs(presaPosicion.getAlto() - getPosicion().getAlto());

        return dx + dy == 1;
        
    }

    public boolean presaEnDiagonal(Posicion presaPosicion){
        int dx = Math.abs(presaPosicion.getAncho() - getPosicion().getAncho());
        int dy = Math.abs(presaPosicion.getAlto() - getPosicion().getAlto());

        return dx == 1 && dy == 1;
    }

    public void nuevaDireccion(Posicion nueva){
        int dx = nueva.getAncho() - getPosicion().getAncho();
        int dy = nueva.getAlto() - getPosicion().getAlto();

        if (dx > 0) {
            setDireccion(Direccion.DERECHA);
        } else if (dx < 0) {
            setDireccion(Direccion.IZQUIERDA);
        } else if (dy > 0) {
            setDireccion(Direccion.ABAJO);
        } else if (dy < 0) {
            setDireccion(Direccion.ARRIBA);
        }
    }

    @Override
    public void SetearPosicion(Posicion nueva, Entorno entorno){
        entorno.getMapa()[getPosicion().getAncho()][getPosicion().getAlto()].sacarDepredador();
        setPosicion(nueva);
        entorno.getMapa()[nueva.getAncho()][nueva.getAlto()].colocarOrganismo(this);
        nuevaDireccion(nueva);
    }

    /* 
    public void memoriaDepredador(Entorno entorno, Memoria memoria){
        Posicion presaPosicion = presaEnVision(entorno);
        if(presaPosicion!=null){
            memoria.setDistanciaNueva(distanciaManhattan(posicion, presaPosicion));
            if(memoria.getDistanciaNueva()<memoria.getMejorDistancia()){
                memoria.setMejorDistancia(memoria.getDistanciaNueva());
            }
        }
        if(memoria.getVisionNueva()!=null){
                memoria.setVisionVieja(memoria.getVisionNueva());
        }
        memoria.setVisionNueva((presaPosicion!=null)? 1:0);
    }
*/
    public boolean puedeAtacar(Entorno entorno){
        Posicion presaPosicion = presaEnVision(entorno);
        if(presaPosicion==null) return false;
        if(presaAlAlcanse(presaPosicion) || presaEnDiagonal(presaPosicion)){
            return true;
        }else{
            return false;
        }
    }
}


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

class Organismo {
    protected ADN adn;
    protected int energia;
    protected Posicion posicion;
    protected boolean vivo;
    protected List<Posicion> memoriaPosicion;

    public Organismo(int energia, Posicion posicion) {
        this();
        this.energia = energia;
        this.posicion = posicion;
        this.vivo = true;
    }

    public Organismo() {
        adn = new ADN();
        memoriaPosicion = new ArrayList<>();
        memoriaPosicion.add(posicion);
    }

    public ADN getAdn() {
        return adn;
    }

    public void setAdn(double velocidad, double vision, double eficiencia, double probExploracion, Movilidad movilidad, double fuerza) {
        adn.setFuerza(fuerza);
        adn.setVelocidad(velocidad);
        adn.setVision(vision);
        adn.setVision(vision);
        adn.setProbExploracion(probExploracion);
        adn.setMovilidad(movilidad);
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }


    public List<Posicion> getMemoriaPosicion() {
        return memoriaPosicion;
    }

    public void setMemoriaPosicion(Posicion posicion) {
        try {
            this.memoriaPosicion.removeFirst();
        } catch (Exception e) {
        }
        this.memoriaPosicion.add(posicion);
    }

    public void SetearPosicionHerbivoro(Posicion nueva,Entorno entorno){
        entorno.getMapa()[getPosicion().getAncho()][getPosicion().getAlto()].sacarHerbivoro();
        setPosicion(nueva);
        entorno.getMapa()[nueva.getAncho()][nueva.getAlto()].colocarOrganismo(this);
    }

    public void SetearPosicionDepredador(Posicion nueva,Entorno entorno){
        entorno.getMapa()[getPosicion().getAncho()][getPosicion().getAlto()].sacarDepredador();
        setPosicion(nueva);
        entorno.getMapa()[nueva.getAncho()][nueva.getAlto()].colocarOrganismo(this);
    }

    public void SetearPosicion(Posicion nueva, Entorno entorno){
        if(this instanceof Depredador){
            entorno.getMapa()[getPosicion().getAncho()][getPosicion().getAlto()].sacarDepredador();
        } else if(this instanceof  Herbivoro){
            entorno.getMapa()[getPosicion().getAncho()][getPosicion().getAlto()].sacarHerbivoro();
        }
        setPosicion(nueva);
        entorno.getMapa()[nueva.getAncho()][nueva.getAlto()].colocarOrganismo(this);
    }

    public void morir(AnalisisDatos datos){
        this.setVivo(false);
        this.setEnergia(0);
    }

    public int movimientoRandom(HashMap<Integer, Double> dic, Entorno entorno, AnalisisDatos datos, int indx,Random random){
        int res = -1;
        while (!dic.isEmpty()) { 
                indx = random.nextInt(4);
                boolean ejecutado = switch (indx) {
                    case 0 -> moverArriba(entorno, datos);
                    case 1 -> moverAbajo(entorno, datos);
                    case 2 -> moverDerecha(entorno, datos);
                    case 3 -> moverIzquierda(entorno, datos);
                    default -> false;
                };
                if (ejecutado) {
                    res=indx;
                    break;
                } else {
                    dic.remove(indx);
                }   
            } 
        return res;
    }

    public int decidirYMover(double[] ouputs,Percepcion percepcion, Entorno entorno, AnalisisDatos datos, double epsilon, Decision decision, Recompensa penalizacionMovInvalido){
        Random random = new Random();
        double parametro = random.nextDouble();
        int res=0;
        int indx=0;
        boolean bandera=true;
        HashMap<Integer, Double> dic = new HashMap<>();
        dic.put(0, ouputs[0]);
        dic.put(1, ouputs[1]);
        dic.put(2, ouputs[2]);
        dic.put(3, ouputs[3]);
        if(energia<=0){
            morir(datos);
        }
        if(parametro>epsilon){
            res = decicionRed(dic,  entorno, random, datos, penalizacionMovInvalido, decision);
            if(!decision.isEjecutado()){
                movimientoRandom(dic, entorno, datos, indx, random);
            }
        }else{
            res = movimientoRandom(dic, entorno, datos, indx, random);
        }
        energia--;
        return res;  
    }

    public int decicionRed(HashMap<Integer, Double> dic, Entorno entorno,Random random, AnalisisDatos datos, Recompensa penalizacionMovInvalido, Decision decision){
        int res;
        int indx;
        double max;
        
            max=Double.NEGATIVE_INFINITY;
            indx=0;
            for (Map.Entry<Integer, Double> e : dic.entrySet()) {
                    if(e.getValue()>max){
                        max=e.getValue();
                        indx=e.getKey();
                    }
                }
            boolean ejecutado = switch (indx) {
                    case 0 -> moverArriba(entorno, datos);
                    case 1 -> moverAbajo(entorno, datos);
                    case 2 -> moverDerecha(entorno, datos);
                    case 3 -> moverIzquierda(entorno, datos);
                    default -> false ;
                };
            if(!ejecutado){
                penalizacionMovInvalido.setRecompensa(-3);
            }

        decision.setEjecutado(ejecutado);
        return indx;
    }

    public boolean  moverArriba(Entorno entorno, AnalisisDatos datos){
        boolean res=false;
        int x = getPosicion().getAncho();
        int y = getPosicion().getAlto();

        int nuevaX =x; int nuevaY = y-1;

        Posicion nueva = new Posicion(nuevaX, nuevaY);
        if(posicionValida(nueva, entorno)){
            SetearPosicion(nueva, entorno);
            res=true;
        }
        return res;
        
    }

    public boolean moverAbajo(Entorno entorno, AnalisisDatos datos){
        boolean res=false;
        int x = getPosicion().getAncho();
        int y = getPosicion().getAlto();

        int nuevaX =x; int nuevaY = y+1;
        Posicion nueva = new Posicion(nuevaX, nuevaY);
        if(posicionValida(nueva, entorno)){
            SetearPosicion(nueva, entorno);
            res=true;
        }
        return res;
    }

    public boolean moverDerecha(Entorno entorno, AnalisisDatos datos){
        boolean res=false;
        int x = getPosicion().getAncho();
        int y = getPosicion().getAlto();

        int nuevaX =x+1; int nuevaY = y;

        Posicion nueva = new Posicion(nuevaX, nuevaY);
        if(posicionValida(nueva, entorno)){
            SetearPosicion(nueva, entorno);
            res=true;
        }
        return res;
    }

    public boolean moverIzquierda(Entorno entorno, AnalisisDatos datos){
        boolean res=false;
        int x = getPosicion().getAncho();
        int y = getPosicion().getAlto();

        int nuevaX =x-1; int nuevaY = y;
        Posicion nueva = new Posicion(nuevaX, nuevaY);
        if(posicionValida(nueva, entorno)){
            SetearPosicion(nueva, entorno);
            res=true;
        }
        return res;
    }

    

    
    public static int distanciaManhattan(Posicion a, Posicion b) {
    return Math.abs(a.getAncho() - b.getAncho())
         + Math.abs(a.getAlto() - b.getAlto());
    }

    public static int distanciaChebyshev(Posicion a, Posicion b) {
    return Math.max(
        Math.abs(a.getAncho() - b.getAncho()),
        Math.abs(a.getAlto() - b.getAlto())
    );
    }

    

    public double distanciaBordeMasCercano(Entorno entorno) {
        int ancho = entorno.getAncho();
        int alto = entorno.getAlto();

        int x = posicion.getAncho();
        int y = posicion.getAlto();

        int distIzq = x;
        int distDer = ancho - x - 1;
        int distArr = y;
        int distAbj = alto - y - 1;

        int min = Math.min(
                    Math.min(distIzq, distDer),
                    Math.min(distArr, distAbj)
                );

        // normalizado entre 0 y 1
        return (double) min / Math.max(ancho, alto);
    }



    //solo funciona con entornos positivos
    public boolean movimientoValidoEnX(int nuevo, Entorno entorno){

        if(nuevo>=0 && nuevo<entorno.getAncho()){
            return true;
        }else{
     
            return false;
        }
    }

    public boolean movimientoValidoEnY(int nuevo, Entorno entorno){
        if(nuevo>=0 && nuevo<entorno.getAlto()){
            return true;
        }else{
           
            return false;
        }
    }

    public Map<Posicion, Double> calcularOpciones(Entorno entorno){
        Map<Posicion, Double> opciones = new HashMap<>();
        Posicion opcion[] = new Posicion[2];

        for (int i =-1; i<=1;i+=2) {
            opcion[0] = new Posicion(posicion.getAncho()+i, posicion.getAlto());
            opcion[1] = new Posicion(posicion.getAncho(), posicion.getAlto()+i);
           
            if(posicionValida(opcion[0], entorno)){
                 
                if(opcion[0].equals(this.memoriaPosicion.getLast())){
                    opciones.put(opcion[0], (1-adn.getProbExploracion()));

                }else{
                    opciones.put(opcion[0],(1.0));
                }
            } if(posicionValida(opcion[1], entorno)){
                 
            
               if(opcion[1].equals(this.memoriaPosicion.getLast())){
                    opciones.put(opcion[1], (1-adn.getProbExploracion()));

                }else{
                    opciones.put(opcion[1],(1.0));
                }
            }
        }
        if(opciones.isEmpty()){

        }
        return opciones;
    }

    public double movimientosDisponibles(Entorno entorno){   //////////////->revisar
        int suma=0;
        int radio=1;
        int posX, posY;
        Posicion current = new Posicion();
        for (int dx = -radio; dx <= radio; dx++) {
            for (int dy = -radio; dy <= radio; dy++){
                if (dx == 0 && dy == 0) continue;

                if (dx*dx + dy*dy > radio*radio) continue;

                posX=getPosicion().getAncho()+dx;
                posY=getPosicion().getAlto()+dy;
                current.setAncho(posX);
                current.setAlto(posY);

                if(posicionValida(current, entorno)){
                    suma++;
                }

            }
        }
        return suma;
    }


    public Posicion detectarPoscionDeDepredador(Entorno entorno){
        int radio= (int) getAdn().getVision();
        for (int dx = -radio; dx <= radio; dx++) {
            for (int dy = -radio; dy <= radio; dy++) {

                if (dx == 0 && dy == 0) continue;

                int x = posicion.getAncho() + dx;
                int y = posicion.getAlto() + dy;

                if (movimientoValidoEnX(x, entorno) && movimientoValidoEnY(y, entorno)){
                    Organismo o = entorno.getMapa()[x][y].getOcupante();
                    if (o instanceof Depredador && o.isVivo()) {
                        return new Posicion(x, y);
                    }
                }
            }   
        }
        return null;
    }


    public boolean posicionValida(Posicion nuevaPosicion, Entorno entorno){
        if(movimientoValidoEnX(nuevaPosicion.getAncho(), entorno) && movimientoValidoEnY(nuevaPosicion.getAlto(), entorno) && entorno.getMapa()[nuevaPosicion.getAncho()][nuevaPosicion.getAlto()].estaLibre() && !nuevaPosicion.equals(this.getPosicion())){
            return true;
        }else{
            return false;
        }
    }

    public boolean celdaValida(Posicion nuevaPosicion, Entorno entorno){
        return entorno.getMapa()[nuevaPosicion.getAncho()][nuevaPosicion.getAlto()].estaLibre();
    }

    public void percivir(Entorno entorno, AnalisisDatos datos, Percepcion percepcion){};

    public double calcularRecompensa(Entorno entorno){
        return 0;
    };
}




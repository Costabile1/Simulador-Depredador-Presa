import java.util.Random;

class Simulador {
    public static void main(String[] args) {
        
        Random rand = new Random();
            int ancho = 8;
            int alto = 8;
            int max= (int) (ancho*alto*0.12);
           
            

            int cantHerbivoros = 1;
            int cantDepredadores = 1;

            Organismo organismos[] = new Organismo[cantHerbivoros+cantDepredadores];

        int sumaVivos;
            int posX,posY;
            int epoch=0;
            
            Percepcion percepcion = new Percepcion();
            Decision decision = new Decision();
            Recompensa penalizacionMovInvalidoDepredador = new Recompensa(0);
            Recompensa penalizacionMovInvalidoHerbivoro = new Recompensa(0);
            Memoria memoria = new Memoria();
            double recompensaDepredador=0;
            double recompensaHerbivoro=0;
            Posicion presaPosicion = new Posicion();
        AnalisisDatos datos = new AnalisisDatos(0,0);

        RedNeuronal modelDepredador = new RedNeuronal(5, 8, 4);
            RedNeuronal modelHerbivoro = new RedNeuronal(5, 8, 4);
            double[] outputdepredador= new double[4];
            double[] inputdepredador= new double[5];
            double[] inputherbivoro = new double[5];
            double[] outputherbivoro = new double[4] ;
            int indxDeccionTomadaDepredador= 0;
            int indxDeccionTomadaHerbivoro= 0;

            //////////////////////////////////////////////////////////////7
        double episodio;
        int espisodioMax=10000;
        double epsilon=0.3;
        for (episodio=0; episodio < espisodioMax; episodio++) {

            Entorno entorno = new Entorno(alto, ancho);

            if(episodio==espisodioMax-1){
                epsilon=0;
            }


            for (int i = 0; i < cantDepredadores; i++) {
                int x, y;
                do {
                    x = rand.nextInt(ancho);
                    y = rand.nextInt(alto);
                } while (entorno.getMapa()[y][x].estaOcupada());

                Depredador d = new Depredador(22,new Posicion(x, y),Direccion.DERECHA);
                d.setAdn(0,9,0.75,0.55,Movilidad.Normal,0.1);
                entorno.getMapa()[x][y].colocarOrganismo(d);
                organismos[i] = d;
            }

            for (int i = cantDepredadores; i < cantDepredadores+cantHerbivoros; i++) {
                int x, y;
                do {
                    x = rand.nextInt(ancho);
                    y = rand.nextInt(alto);
                } while (entorno.getMapa()[y][x].estaOcupada());

                Herbivoro h = new Herbivoro(23,new Posicion(x, y));
                h.setAdn(0,2,0.87,0.99,Movilidad.Normal,10);
                entorno.getMapa()[x][y].colocarOrganismo(h);
                organismos[i] = h;
            }

            //simulacion
            
            
    
            ///////////
            

            
            epoch=0;
            do { 
     
                epoch++;
                sumaVivos=0;
                recompensaDepredador=0;
                recompensaHerbivoro=0;
                penalizacionMovInvalidoDepredador.setRecompensa(0);
                penalizacionMovInvalidoHerbivoro.setRecompensa(0);

                ///DEPREDADOR
                if(organismos[0].isVivo()){
                        sumaVivos++; 
                        organismos[0].percivir(entorno,datos, percepcion);

                        inputdepredador = percepcion.toArray();
                        outputdepredador = modelDepredador.decidir(inputdepredador);

                        indxDeccionTomadaDepredador = organismos[0].decidirYMover(outputdepredador, percepcion, entorno, datos,epsilon,decision, penalizacionMovInvalidoDepredador);
                        if(organismos[0]  instanceof Depredador){
                        recompensaDepredador = ((Depredador) organismos[0]).calcularRecompensa(entorno, memoria, epoch);
                        recompensaDepredador += penalizacionMovInvalidoDepredador.getRecompensa();
                        }
                        
                    }
                    
                    

                    ////HERBIVORO
                  

                     if(organismos[1].isVivo()){
                        sumaVivos++; 
                        organismos[1].percivir(entorno,datos, percepcion);
                        inputherbivoro = percepcion.toArray();
                        outputherbivoro = modelHerbivoro.decidir(inputherbivoro);
                        indxDeccionTomadaHerbivoro = organismos[1].decidirYMover(outputherbivoro, percepcion, entorno, datos,epsilon,decision,penalizacionMovInvalidoHerbivoro);
                        recompensaHerbivoro = ((Herbivoro) organismos[1]).calcularRecompensa(entorno, (Depredador)organismos[0],datos);
                        recompensaHerbivoro += penalizacionMovInvalidoHerbivoro.getRecompensa();
                    }
                    
                    
               
                ///GRAFICOS
                if(episodio==espisodioMax-1){
                    
                    render(entorno);
                   
                }
                ///ACCIONES
                    if(organismos[0].getPosicion().equals(organismos[1].getPosicion()) && organismos[0].isVivo() && organismos[1].isVivo()){
                        organismos[1].morir(datos);
                        datos.setWinsDepredador(datos.getWinsDepredador()+1);
                        recompensaDepredador+=5;
                        recompensaHerbivoro-=5;
                    }

                    if(((Depredador)organismos[0]).puedeAtacar(entorno) &&  organismos[0].isVivo() && organismos[1].isVivo()){
                        ((Depredador) organismos[0]).SetearPosicionDepredador(organismos[0].getPosicion(), entorno);
                        organismos[1].morir(datos);
                        datos.setWinsDepredador(datos.getWinsDepredador()+1);
                        recompensaDepredador+=5;
                        recompensaHerbivoro-=5;
                     }
                    
                if(episodio==espisodioMax-1){
                    System.out.println("Recompensa Depredador: " + recompensaDepredador);
                    System.out.println("recompensa Herbivoro: " + recompensaHerbivoro);
                }
                
               
                ///RECOMPENSAS
                modelDepredador.aprender(inputdepredador, modelDepredador.lastHidden , indxDeccionTomadaDepredador, recompensaDepredador, 0.01);
                modelHerbivoro.aprender(inputherbivoro, modelHerbivoro.lastHidden, indxDeccionTomadaHerbivoro, recompensaHerbivoro, 0.01);

                epsilon *= 0.5;       // decay
                //epsilon = Math.max(0.05, epsilon);
            } while(sumaVivos>1);
            if(episodio%(espisodioMax/10)==0 & episodio!=0){
                System.out.println("episodio: " + episodio);
                System.out.println(datos.toString());
                System.out.println("%depredador: " + ((datos.getWinsDepredador())/episodio)*100);
                System.out.println("%herbivoro: " + ((datos.getWinsHerbivoro())/episodio)*100);
                int suma=0;
                for (Integer elem : datos.getListaEpoch()) {
                    suma+=elem;
                }
                System.out.println("media de Partida: " + suma/datos.getListaEpoch().size());
            }
            datos.getListaEpoch().add(epoch);
            
        }
        System.out.println(datos.toString());
        System.out.println("%depredador: " + ((datos.getWinsDepredador())/episodio)*100);
        System.out.println("%herbivoro: " + ((datos.getWinsHerbivoro())/episodio)*100);
        int suma=0;
        for (Integer elem : datos.getListaEpoch()) {
            //System.out.println(elem);
            suma+=elem;
        }
        System.out.println("media de Partida: " + suma/datos.getListaEpoch().size());
       
}

    public static void render(Entorno entorno) {
        System.out.print("\033[H\033[2J"); // limpia pantalla
        System.out.flush();
    for (int y = 0; y < entorno.getAlto(); y++) {
        for (int x = 0; x < entorno.getAncho(); x++) {
            Celda c = entorno.getMapa()[x][y];

            if (c.tieneDepredador()) System.out.print("D ");
            else if (c.tieneHerbivoro()) System.out.print("H ");
            else if (c.TieneRecurso()) System.out.print("R ");
            else System.out.print(". ");
        }
        System.out.println();
    }
    System.out.println("----------------------------------------------------");
    }

}

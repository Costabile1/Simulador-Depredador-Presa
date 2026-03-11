public class Celda {
    private boolean tieneRecurso;
    private Organismo ocupante;
    private Obstaculo obstaculo;

    public Organismo getOcupante() {
        return ocupante;
    }

     public void setOcupante(Organismo ocupante) {
         this.ocupante = ocupante;
     }

    public Celda( boolean tieneRecurso, Organismo ocupante, Obstaculo obstaculo) {
        this();
        this.tieneRecurso = tieneRecurso;
        this.ocupante = ocupante;
        this.obstaculo = obstaculo;
    }

    public Celda() {
    }

    public boolean isTieneRecurso() {
        return tieneRecurso;
    }

    public Obstaculo getObstaculo() {
        return obstaculo;
    }

    public void setObstaculo(Obstaculo obstaculo) {
        this.obstaculo = obstaculo;
    }

    public boolean TieneRecurso() {
        return tieneRecurso;
    }

    public void setTieneRecurso(boolean tieneRecurso) {
        this.tieneRecurso = tieneRecurso;
    }

    public boolean estaOcupada(){
        return getOcupante()!=null;
    }

    public void colocarOrganismo(Organismo organismo){
        if (ocupante != null) {

        }
        setOcupante(organismo);
    }

    public boolean estaLibre(){

        return getObstaculo()==null;
        
    }

    public boolean  tieneDepredador(){
        return getOcupante() instanceof Depredador && getOcupante().isVivo();
    }

    public boolean tieneHerbivoro(){
        return getOcupante() instanceof Herbivoro && getOcupante().isVivo();
    }

    public void sacarHerbivoro(){
        if(getOcupante()==null){
        }
        if(getOcupante() instanceof Herbivoro){
            setOcupante(null);
        }
    }
    
    public void sacarDepredador(){
        if(getOcupante() instanceof Depredador){
            setOcupante(null);
        }
    }
    
}

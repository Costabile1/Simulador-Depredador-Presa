public class Memoria {
    private Integer distanciaNueva;
    private Integer distanciaVieja;
    private Integer mejorDistancia;
    private Integer visionNueva;
    private Integer visionVieja;

    public Memoria(Integer distanciaNueva, Integer distanciaVieja) {
        this.distanciaNueva = distanciaNueva;
        this.distanciaVieja = distanciaVieja;
        this.mejorDistancia=999;
    }

    

    public Memoria() {
        this.mejorDistancia=999;
    }



    public Integer getVisionNueva() {
        return visionNueva;
    }



    public void setVisionNueva(Integer visionNueva) {
        this.visionNueva = visionNueva;
    }



    public Integer getVisionVieja() {
        return visionVieja;
    }



    public void setVisionVieja(Integer visionVieja) {
        this.visionVieja = visionVieja;
    }



    public Integer getDistanciaNueva() {
        return distanciaNueva;
    }



    public void setDistanciaNueva(Integer distanciaNueva) {
        this.distanciaNueva = distanciaNueva;
    }



    public Integer getDistanciaVieja() {
        return distanciaVieja;
    }



    public void setDistanciaVieja(Integer distanciaVieja) {
        this.distanciaVieja = distanciaVieja;
    }



    public Integer getMejorDistancia() {
        return mejorDistancia;
    }



    public void setMejorDistancia(Integer mejorDistancia) {
        this.mejorDistancia = mejorDistancia;
    }



   


  

    
}

public class Decision {
    private int direccion;
    private boolean ejecutado;

    public Decision() {
    }


    public Decision(int direccion, boolean ejecutado) {
        this.direccion = direccion;
        this.ejecutado = ejecutado;
    }


    public int getDireccion() {
        return direccion;
    }


    public void setDireccion(int direccion) {
        this.direccion = direccion;
    }


    public boolean isEjecutado() {
        return ejecutado;
    }


    public void setEjecutado(boolean ejecutado) {
        this.ejecutado = ejecutado;
    }

  
    
    
}

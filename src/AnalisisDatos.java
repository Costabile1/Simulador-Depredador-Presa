
import java.util.ArrayList;
import java.util.List;

public class AnalisisDatos {
    private int winsDepredador;
    private int winsHerbivoro;
    private List<Integer> listaEpoch = new ArrayList<>();

    public AnalisisDatos(int winsDepredador, int winsHerbivoro) {
        this.winsDepredador = winsDepredador;
        this.winsHerbivoro = winsHerbivoro;
    }

    

    public int getWinsDepredador() {
        return winsDepredador;
    }



    public void setWinsDepredador(int winsDepredador) {
        this.winsDepredador = winsDepredador;
    }



    public int getWinsHerbivoro() {
        return winsHerbivoro;
    }



    public void setWinsHerbivoro(int winsHerbivoro) {
        this.winsHerbivoro = winsHerbivoro;
    }



    public AnalisisDatos() {
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AnalisisDatos{");
        sb.append("winsDepredador=").append(winsDepredador);
        sb.append(", winsHerbivoro=").append(winsHerbivoro);
        sb.append('}');
        return sb.toString();
    }



    public List<Integer> getListaEpoch() {
        return listaEpoch;
    }



    public void setListaEpoch(List<Integer> listaEpoch) {
        this.listaEpoch = listaEpoch;
    }

    

    

}

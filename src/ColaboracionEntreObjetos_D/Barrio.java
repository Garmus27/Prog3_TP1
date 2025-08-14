package D;
import java.util.ArrayList;
import java.util.List;
public class Barrio {
    private long id;
    private String nombre;
    private String emperesaConstructora;
    private List<Vivienda> viviendas;

    // punto 3

    public  double getSuperficietotalCubierta(){

        return this.viviendas.stream()
                .flatMap(vivienda -> vivienda.getHabitaciones().stream())
                .mapToDouble(Habitacion::getMetrosCuadrados)
                .sum();
    }

    // punto 1
    public double getSuperficioeTotalDelTerreno(){
        double terrenoTotal = 0;
        for(Vivienda v : viviendas){
            terrenoTotal = terrenoTotal + v.getSuperficeTerreno();
        }
        return terrenoTotal;
    }


    public void addVivienda(Vivienda vivienda){
        if(viviendas==null) viviendas= new ArrayList<>();
        viviendas.add(vivienda);
        vivienda.setBarrio(this);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmperesaConstructora() {
        return emperesaConstructora;
    }

    public void setEmperesaConstructora(String emperesaConstructora) {
        this.emperesaConstructora = emperesaConstructora;
    }

    public List<Vivienda> getViviendas() {
        return viviendas;
    }

    public void setViviendas(List<Vivienda> viviendas) {
        this.viviendas = viviendas;
    }
}

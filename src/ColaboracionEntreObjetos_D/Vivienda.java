package D;
import java.util.ArrayList;
import java.util.List;
public class Vivienda {
    private long id;
    private String calle;
    private int numero;
    private double superficeTerreno;
    private Barrio barrio;
    private List<Habitacion> habitaciones;

    //punto2
    public double getmetrosCuadradosCubiertos(){
        double terrenoTotal= 0;
        for( Habitacion h : habitaciones){
            terrenoTotal = terrenoTotal + h.getMetrosCuadrados();
        }
        if(terrenoTotal < this.getSuperficeTerreno()){
            throw new IllegalStateException("El total de la superficie de las habitaciones no puede superar la superficie del terreno");
        } else{
            return terrenoTotal;
        }
    }


    public void addHabitacion(Habitacion habitacion){
        if(habitaciones==null) habitaciones= new ArrayList<>();
        habitaciones.add(habitacion);
        habitacion.setVivienda(this);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getSuperficeTerreno() {
        return superficeTerreno;
    }

    public void setSuperficeTerreno(double superficeTerreno) {
        this.superficeTerreno = superficeTerreno;
    }

    public Barrio getBarrio() {
        return barrio;
    }

    public void setBarrio(Barrio barrio) {
        this.barrio = barrio;
    }

    public List<Habitacion> getHabitaciones() {
        return habitaciones;
    }

    public void setHabitaciones(List<Habitacion> habitaciones) {
        this.habitaciones = habitaciones;
    }
}

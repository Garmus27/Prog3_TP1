package B;

import java.util.ArrayList;
import java.util.List;

public class Empleado {
    private String nombre;
    private long cuit;
    private String domicilio;
    private String email;
    private List<Asistencia> asistencias;
    private List<Tardanza> tardanzas;
    private RegimenHorario regimenHorario;

    public void addAsistencia(Asistencia asistencia){
        if(this.asistencias == null) this.asistencias = new ArrayList<>();
        asistencia.setEmpleado(this);
    }

    public List<Asistencia> getAsistencias(int mes, int anio){

        List<Asistencia>asistenciasMatch= new ArrayList<>();
        for (Asistencia a: this.asistencias){
            if(a.getFecha().getYear() == anio){
                if(a.getFecha().getMonth() == mes){
                    asistenciasMatch.add(a);
                }
            }
        }
        return asistenciasMatch;

    }

    public List<Tardanza> getDiasConTardanzas(int mes, int anio){

        List<Tardanza> tardanzasMatch = new ArrayList<>();
        for (Tardanza t: this.tardanzas){
            if(t.getFecha().getYear() == anio){
                if(t.getFecha().getMonth() == mes){
                    for(Asistencia a: getAsistencias(mes,anio)){
                        if (a.getHora()== this.regimenHorario.getHoraIngreso()){
                            if (a.getMinutos()>this.regimenHorario.getMinutoIngreso()){
                                tardanzasMatch.add(t);
                            }
                        }

                    }
                }
            }
        }
        return tardanzasMatch;

    }




}

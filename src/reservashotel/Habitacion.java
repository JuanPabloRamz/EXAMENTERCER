
package reservashotel;

public class Habitacion {
    private int habitacionNueva;
    private String tipoHabitacion;
    private double precioxNoche;
    private String estado;
    
    public Habitacion(int habitacionNueva, String tipoHabitacion, double precioxNoche,String estado){
        this.habitacionNueva = habitacionNueva;
        this.tipoHabitacion = tipoHabitacion;
        this.precioxNoche = precioxNoche;
        this.estado = estado;
                
    }

    public int getHabitacionNueva() {
        return habitacionNueva;
    }

    public void setHabitacionNueva(int habitacionNueva) {
        this.habitacionNueva = habitacionNueva;
    }

    public String getTipoHabitacion() {
        return tipoHabitacion;
    }

    public void setTipoHabitacion(String tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public double getPrecioxNoche() {
        return precioxNoche;
    }

    public void setPrecioxNoche(double precioxNoche) {
        this.precioxNoche = precioxNoche;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}

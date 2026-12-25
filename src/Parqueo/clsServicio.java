
package Parqueo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class clsServicio {
    
     // Atributos de la clase
    private int Cant_Unidades;
    private double Precio_Unidad;
    private LocalDate Fecha_Desde;
    private LocalDate Fecha_Hasta;
    private double Monto_Pagar;

    // Constructor
    public clsServicio() {

        Cant_Unidades = 0;
        Precio_Unidad = 0;
        Fecha_Desde = null;
        Fecha_Hasta = null;
        Monto_Pagar = 0;
    }

    // Obtener y modificar atributos

    public int getCant_Unidades() {
        return Cant_Unidades;
    }

    public void setCant_Unidades(int Cant_Unidades) {
        this.Cant_Unidades = Cant_Unidades;
    }

    public double getPrecio_Unidad() {
        return Precio_Unidad;
    }

    public void setPrecio_Unidad(double Precio_Unidad) {
        this.Precio_Unidad = Precio_Unidad;
    }

    public LocalDate getFecha_Desde() {
        return Fecha_Desde;
    }

    public void setFecha_Desde(LocalDate Fecha_Desde) {
        this.Fecha_Desde = Fecha_Desde;
    }

    public LocalDate getFecha_Hasta() {
        return Fecha_Hasta;
    }

    public void setFecha_Hasta(LocalDate Fecha_Hasta) {
        this.Fecha_Hasta = Fecha_Hasta;
    }

    public double getMonto_Pagar() {
        return Monto_Pagar;
    }

    public void setMonto_Pagar(double Monto_Pagar) {
        this.Monto_Pagar = Monto_Pagar;
    }

    // Metodo Calcular_Descuento solicitado en la rubrica
    public void Calcular_Descuento(int Porcentaje) {

        if (Porcentaje < 0 || Porcentaje > 100) {
            throw new IllegalArgumentException(
                "El porcentaje debe estar entre 0 y 100."
            );
        }

        double descuento = Monto_Pagar * Porcentaje / 100.0;

        Monto_Pagar = Monto_Pagar - descuento;
    }

    // Metodo Aplicar_Descuento conservado de las instrucciones
    public void Aplicar_Descuento(int Porcentaje) {

        Calcular_Descuento(Porcentaje);
    }

    // Metodo para calcular el monto a pagar
    public void Calcular_Monto() {

        if (Fecha_Desde == null || Fecha_Hasta == null) {
            throw new IllegalStateException(
                "Debe establecer las fechas."
            );
        }

        if (Fecha_Hasta.isBefore(Fecha_Desde)) {
            throw new IllegalStateException(
                "La fecha final no puede ser anterior."
            );
        }

        long diferenciaDias = ChronoUnit.DAYS.between(
            Fecha_Desde, Fecha_Hasta
        );

        Monto_Pagar = diferenciaDias *
                      Precio_Unidad *
                      Cant_Unidades;
    }

    // Metodo para calcular la fecha de devolucion
    public void Calcular_FechaDevolucion() {

        if (Fecha_Desde == null) {
            throw new IllegalStateException(
                "Debe establecer Fecha_Desde."
            );
        }

        Fecha_Hasta = Fecha_Desde.plusWeeks(1);
    }
}
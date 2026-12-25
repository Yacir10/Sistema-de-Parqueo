
package Parqueo;


public class NodoResultados {
    
    private String Nombre_Cliente;
    private double Monto_Pagar;
    private int Cant_Unidades;

    // Constructor
    public NodoResultados() {
        Nombre_Cliente = "";
        Monto_Pagar = 0;
        Cant_Unidades = 0;
    }

    // Obtener nombre del cliente
    public String getNombre_Cliente() {
        return Nombre_Cliente;
    }

    // Modificar nombre del cliente
    public void setNombre_Cliente(String Nombre_Cliente) {
        this.Nombre_Cliente = Nombre_Cliente;
    }

    // Obtener monto a pagar
    public double getMonto_Pagar() {
        return Monto_Pagar;
    }

    // Modificar monto a pagar
    public void setMonto_Pagar(double Monto_Pagar) {
        this.Monto_Pagar = Monto_Pagar;
    }

    // Obtener cantidad de unidades
    public int getCant_Unidades() {
        return Cant_Unidades;
    }

    // Modificar cantidad de unidades
    public void setCant_Unidades(int Cant_Unidades) {
        this.Cant_Unidades = Cant_Unidades;
    }
}


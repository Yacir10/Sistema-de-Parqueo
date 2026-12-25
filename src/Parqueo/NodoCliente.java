
package Parqueo;


public class NodoCliente {
    
    // Atributos del cliente
     private int Codigo_Cliente;
    private String Nombre;
    private int Numero_Identificacion;
    private int Edad;

    // Constructor
    public NodoCliente() {
        Codigo_Cliente = 0;
        Nombre = "";
        Numero_Identificacion = 0;
        Edad = 0;
    }

    // Obtener código del cliente
    public int getCodigo_Cliente() {
        return Codigo_Cliente;
    }

    public void setCodigo_Cliente(int Codigo_Cliente) {
        this.Codigo_Cliente = Codigo_Cliente;
    }

    // Obtener nombre
    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    // Obtener número de identificación
    public int getNumero_Identificacion() {
        return Numero_Identificacion;
    }

    public void setNumero_Identificacion(int Numero_Identificacion) {
        this.Numero_Identificacion = Numero_Identificacion;
    }

    // Obtener edad
    public int getEdad() {
        return Edad;
    }

    public void setEdad(int Edad) {
        this.Edad = Edad;
    }
}
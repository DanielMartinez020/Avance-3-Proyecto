package avance.pkg2;


import java.io.Serializable;
import java.util.HashMap;

public class Peticion implements Serializable {
    private static final long serialVersionUID = 1L;

    Peticion() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public enum Tipo {
        LOGIN,
        CREAR_USUARIO,
        REGISTRAR_CLIENTE,
        REGISTRAR_PRODUCTO,
        CREAR_FACTURA,
        OBTENER_PRODUCTOS,
        OBTENER_CLIENTES
    }

    public Tipo tipo;
    public HashMap<String, String> datos;

    public Peticion(Tipo tipo) {
        this.tipo = tipo;
        this.datos = new HashMap<>();
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public HashMap<String, String> getDatos() {
        return datos;
    }

    public void agregarDato(String clave, String valor) {
        datos.put(clave, valor);
    }
}

package avance.pkg2;

import java.io.*;
import java.net.*;
import java.sql.*;
import avance.pkg2.Peticion;
import avance.pkg2.Respuesta;




public class ClienteHandler implements Runnable {

    private Socket socket;
    private ObjectInputStream in;
    private ObjectOutputStream out;

    public ClienteHandler(Socket socket) {
        this.socket = socket;
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
    try {
        while (true) {
            Peticion peticion = (Peticion) in.readObject();
            Respuesta respuesta;

            switch (peticion.getTipo()) {
                case LOGIN:
                    String usuario = peticion.getDatos().get("usuario");
                    String clave = peticion.getDatos().get("clave");
                    if (autenticarUsuario(usuario, clave)) {
                        respuesta = new Respuesta(true, "Login correcto");
                    } else {
                        respuesta = new Respuesta(false, "Usuario o contraseña incorrectos");
                    }
                    break;

                case CREAR_USUARIO:
                    String nuevoUsuario = peticion.getDatos().get("usuario");
                    String nuevaClave = peticion.getDatos().get("clave");
                    if (registrarUsuario(nuevoUsuario, nuevaClave)) {
                        respuesta = new Respuesta(true, "Usuario registrado");
                    } else {
                        respuesta = new Respuesta(false, "Error al registrar usuario");
                    }
                    break;

                default:
                    respuesta = new Respuesta(false, "Solicitud no reconocida");
            }

            out.writeObject(respuesta);
            out.flush();
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}

    private boolean autenticarUsuario(String usuario, String clave) {
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT * FROM usuarios WHERE nombreUsuario=? AND contrasena=?")) {
            ps.setString(1, usuario);
            ps.setString(2, clave);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean registrarUsuario(String usuario, String clave) {
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO usuarios(nombreUsuario, contrasena) VALUES (?, ?)")) {
            ps.setString(1, usuario);
            ps.setString(2, clave);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }
}

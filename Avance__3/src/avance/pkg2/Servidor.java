package avance.pkg2;

import java.io.*;
import java.net.*;
import java.util.*;

public class Servidor {

    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(3092)) {
            System.out.println("Servidor escuchando en puerto 3092");
            while (true) {
                Socket cliente = server.accept();
                new Thread(new ClienteHandler(cliente)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

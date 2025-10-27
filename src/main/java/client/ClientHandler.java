package client;

import server.Server;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import static server.Server.clients;

/**
 * Manejador de cliente en el servidor
 * Cada cliente conectado va a tener su propio ClientHandler ejecutándose en un hilo separado
 */
public class ClientHandler implements Runnable {

    private Socket socket;
    private PrintWriter out;
    private String username;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            // Recibimos el nombre del usuario
            username = in.readLine();
            synchronized (clients) {
                clients.put(username, out);
            }

            sendConnectedUsers();
            broadcast("Servidor: " + username + " se unió al chat");

            String message;
            while ((message = in.readLine()) != null) {
                if (message.equalsIgnoreCase("chao")) {
                    break;
                } else if (message.equalsIgnoreCase("/lista")) {
                    sendConnectedUsers();
                } else if (message.contains(":")) {
                    sendPrivateMessage(message);
                } else {
                    broadcast("[" + username + "]: " + message);
                }
            }
        } catch (IOException e) {
            System.err.println("Error con el cliente " + username);
        } finally {
            closeConnection();
        }
    }

    /**
     * Envía la lista de usuarios conectados al cliente actual
     */
    private void sendConnectedUsers() {
        String list = String.join(", ", clients.keySet());
        out.println("Usuarios conectados: " + list);
    }

    /**
     * Envía un mensaje privado entre dos usuarios
     */
    private void sendPrivateMessage(String message) {
        String[] parts = message.split(":", 2);
        if (parts.length < 2) return;

        String targetUser = parts[0].trim();
        String text = parts[1].trim();

        PrintWriter targetOut = clients.get(targetUser);
        if (targetOut != null) {
            targetOut.println("[" + username + " -> you]: " + text);
            out.println("[you -> " + targetUser + "]: " + text);
        } else {
            out.println("Error: No se encontró el usuario");
        }
    }

    /**
     * Envía un mensaje a todos los usuarios conectados
     */
    private void broadcast(String message) {
        synchronized (clients) {
            for (PrintWriter pw : clients.values()) {
                pw.println(message);
            }
        }
    }

    /**
     * Cierra la conexión del cliente y lo elimina del mapa de usuarios
     */
    private void closeConnection() {
        if (username != null) {
            synchronized (clients) {
                clients.remove(username);
            }
            broadcast("Servidor: " + username + " ha abandonado el chat");
            sendConnectedUsers();
        }
        try {
            socket.close();
        } catch (IOException e) {
            System.err.println("Error al cerrar conexión con el cliente " + username);
        }
    }
}

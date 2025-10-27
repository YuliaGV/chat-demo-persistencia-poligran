package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/**
 * Cliente de chat que se conecta al servidor
 */
public class Client {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 5000;

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private Scanner scanner;
    private String username;
    private boolean running = true;

    public void start() {
        try {
            System.out.println("Conectándose al servidor...");
            socket = new Socket(SERVER_HOST, SERVER_PORT);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            scanner = new Scanner(System.in);

            System.out.println("Conexón exitosa al servidor\n");

            // Hilo que escucha mensajes del servidor
            new Thread(() -> {
                try {
                    String message;
                    while ((message = in.readLine()) != null) {
                        System.out.println(message);
                    }
                } catch (IOException e) {
                    System.out.println("El servidor cerró la conexión");
                }
            }).start();

            // Solicitamos nombre de usuario y le mostramos las instrucciones
            System.out.print("Ingrese su nombre: ");
            username = scanner.nextLine();
            out.println(username);

            showInstructions();

            // Bucle para enviar mensajes
            while (running) {
                String message = scanner.nextLine().trim();
                if (message.isEmpty()) continue;

                out.println(message);

                if (message.equalsIgnoreCase("chao") || message.equalsIgnoreCase("/exit")) {
                    running = false;
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println("Error en la conexión: " + e.getMessage());
        } finally {
            closeConnection();
        }
    }

    /**
     * Muestra las instrucciones de uso del chat
     */
    private void showInstructions() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║        INSTRUCCIONES DE USO                ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║ • Para ver usuarios conectados: /lista     ║");
        System.out.println("║ • Para enviar mensaje: usuario: mensaje    ║");
        System.out.println("║ • Ejemplo: poli01: Hola, ¿cómo estás?     ║");
        System.out.println("║ • Para salir del chat: chao                ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
    }

    /**
     * Se cierra la conexión del cliente y libera recursos
     */
    private void closeConnection() {
        try {
            running = false;
            if (out != null) out.close();
            if (in != null) in.close();
            if (socket != null) socket.close();
            if (scanner != null) scanner.close();
            System.out.println("Desconectado del chat. Adiós");
        } catch (IOException e) {
            System.out.println("Hubo un error cerrando la conexión: " + e.getMessage());
        }
    }

    /**
     * Método principal para ejecutar el cliente
     */
    public static void main(String[] args) {
        new Client().start();
    }
}

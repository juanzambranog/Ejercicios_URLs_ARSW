import java.io.*;
import java.net.*;
import java.util.Scanner;

public class SimpleBrowser {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Pedir la URL al usuario
            System.out.print("Ingrese una URL (ejemplo: http://www.google.com): ");
            String inputUrl = scanner.nextLine();

            // Crear objeto URL
            URL url = new URL(inputUrl);

            // Abrir un BufferedReader para leer los datos de la URL
            BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()));

            // Crear un archivo resultado.html
            BufferedWriter writer = new BufferedWriter(new FileWriter("resultado.html"));

            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }

            reader.close();
            writer.close();

            System.out.println("El contenido se ha guardado en 'resultado.html'.");
            System.out.println("Abra el archivo con un navegador para ver el resultado.");

        } catch (MalformedURLException e) {
            System.out.println("La URL no es válida: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error al leer o escribir datos: " + e.getMessage());
        }

        scanner.close();
    }
}

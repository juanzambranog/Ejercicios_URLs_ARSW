import java.net.*;

public class URLInfo {
    public static void main(String[] args) {
        try {
            // Creamos el objeto URL
            URL url = new URL("http://ldbn.escuelaing.edu.co:80/index.html?curso=ARSW#seccion1");

            // Imprimir los 8 métodos
            System.out.println("Protocol: " + url.getProtocol());
            System.out.println("Authority: " + url.getAuthority());
            System.out.println("Host: " + url.getHost());
            System.out.println("Port: " + url.getPort());
            System.out.println("Path: " + url.getPath());
            System.out.println("Query: " + url.getQuery());
            System.out.println("File: " + url.getFile());
            System.out.println("Ref: " + url.getRef());

        } catch (MalformedURLException e) {
            System.out.println("URL mal formada: " + e.getMessage());
        }
    }
}

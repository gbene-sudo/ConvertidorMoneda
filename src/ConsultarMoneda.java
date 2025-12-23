import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultarMoneda {
    public ResultadoConversion convertir(String monedaBase, String monedaFinal, double cantidad){
        String url = "https://v6.exchangerate-api.com/v6/0489f0f4d76c7546805dfd47/pair/" + monedaBase + "/" + monedaFinal + "/" + cantidad;

    /// Creando el client
        HttpClient cliente = HttpClient.newHttpClient();

    /// Creando la request
        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

    /// Obteniendo la response de la API
        try{ // sin este try el .send no funciona
            HttpResponse<String> respuesta = cliente
                    .send(solicitud, HttpResponse.BodyHandlers.ofString());
            /// Transformando de Json a un objeto de tipo ResultadoConversion usando Gson
            return new Gson().fromJson(respuesta.body(),ResultadoConversion.class);
        } catch (Exception e){
            throw new RuntimeException("MONEDA NO ENCONTRADA");
        }
    }
}

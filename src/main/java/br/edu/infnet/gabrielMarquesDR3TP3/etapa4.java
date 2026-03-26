package br.edu.infnet.gabrielMarquesDR3TP3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class etapa4 {
    public static void getEntidadeParametros(String categoria, int limite){
     try {
        URL url = new URL("https://apichallenges.eviltester.com/sim/entities?categoria=" + categoria + "&limite=" + limite);

        System.out.println("URL final: " + url.toString());

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("GET");

        int statusCode = conn.getResponseCode();
        System.out.println("Status Code entidade:"+ statusCode);

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));

        StringBuilder response = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            response.append(line);
        }

        reader.close();

        System.out.println("Response Body");
        System.out.println(response.toString());

        conn.disconnect();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}

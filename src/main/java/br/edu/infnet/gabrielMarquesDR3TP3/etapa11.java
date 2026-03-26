package br.edu.infnet.gabrielMarquesDR3TP3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class etapa11 {
    public static void optionsAllow() {
        try {
            URL url = new URL("https://apichallenges.eviltester.com/sim/entities");

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("OPTIONS");

            int statusCode = conn.getResponseCode();
            System.out.println("Status Code: " + statusCode);

            String allowedMethods = conn.getHeaderField("Allow");
            System.out.println("Métodos permitidos: " + allowedMethods);

            conn.disconnect();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

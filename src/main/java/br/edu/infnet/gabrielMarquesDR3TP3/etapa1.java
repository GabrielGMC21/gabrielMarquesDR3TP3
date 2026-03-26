package br.edu.infnet.gabrielMarquesDR3TP3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class etapa1 {
     public static void getSimples(){
         try {
             URL url = new URL("https://apichallenges.eviltester.com/sim/entities");

             HttpURLConnection conn = (HttpURLConnection) url.openConnection();

             conn.setRequestMethod("GET");

             int statusCode = conn.getResponseCode();
             System.out.println("Status Code: " + statusCode);

             BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));

             StringBuilder response = new StringBuilder();
             String line;

             while ((line = reader.readLine()) != null) {
                 response.append(line);
             }

             reader.close();

             System.out.println("Response Body:");
             System.out.println(response.toString());

             conn.disconnect();

         } catch (Exception e) {
             e.printStackTrace();
         }
     }
}

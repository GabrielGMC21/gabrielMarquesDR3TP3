package br.edu.infnet.gabrielMarquesDR3TP3;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class etapa8 {

    public static void handler(int id, String name){
        System.out.println("atualizando entidade " + id + " com nome " + name);
        updatePUTEntidade(id, name);
        System.out.println("Resultado da atualização:");
        getEntidadeAtualizada(id);
    }

    public static void updatePUTEntidade(int id, String name){
        try {
            URL url = new URL("https://apichallenges.eviltester.com/sim/entities/" + id);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("PUT");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");

            try(DataOutputStream out = new DataOutputStream(conn.getOutputStream())) {
                String jsonInputString = "{\"name\": \"" + name + "\"}";
                out.writeBytes(jsonInputString);
                out.flush();
            }

            int statusCode = conn.getResponseCode();
            System.out.println("Status Code: " + statusCode);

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

    public static void getEntidadeAtualizada(int id) {
        try {
            URL url = new URL("https://apichallenges.eviltester.com/sim/entities/" + id);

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

            System.out.println("Response Body");
            System.out.println(response.toString());

            conn.disconnect();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

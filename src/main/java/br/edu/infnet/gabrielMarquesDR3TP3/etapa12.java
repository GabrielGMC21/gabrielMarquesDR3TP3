package br.edu.infnet.gabrielMarquesDR3TP3;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class etapa12 {

    public static void handler(){
        System.out.println("\nPegar todos os itens:");
        getAll();
        System.out.println("\nGerar um ISBN:");
        String ISBNA = getISBNAleatorio();
        System.out.println("\nCriar um item:");
        int id = criarItem(ISBNA);
        System.out.println("\nAtualizar o item criado:");
        atualizarItem(ISBNA, id);
        System.out.println("\nDeletar o item criado:");
        deleteItem(id);
    }

    public static void getAll(){
        try {
            URL url = new URL("https://apichallenges.eviltester.com/simpleapi/items");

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

    public static String getISBNAleatorio() {
        try {
            URL url = new URL("https://apichallenges.eviltester.com/simpleapi/randomisbn");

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

            String responseString = response.toString();

            System.out.println("Response Body:");
            System.out.println(responseString);

            conn.disconnect();

            return responseString;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static int criarItem(String ISBNA){
        try {
            URL url = new URL("https://apichallenges.eviltester.com/simpleapi/items");

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");

            try(DataOutputStream out = new DataOutputStream(conn.getOutputStream())) {
                String jsonInputString = "{"
                        + "\"type\": \"book\","
                        + "\"isbn13\": \""+ ISBNA + "\","
                        + "\"price\": 5.99,"
                        + "\"numberinstock\": 5"
                        + "}";
                out.writeBytes(jsonInputString);
                out.flush();
            }

            int statusCode = conn.getResponseCode();
            System.out.println("Status Code:" + statusCode);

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

            JSONObject json = new JSONObject(String.valueOf(response));

            return json.getInt("id");

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static void atualizarItem(String ISBNA, int id){
        try {
            URL url = new URL("https://apichallenges.eviltester.com/simpleapi/items/" + id);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("PUT");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");

            try(DataOutputStream out = new DataOutputStream(conn.getOutputStream())) {
                String jsonInputString = "{"
                        + "\"type\": \"cd\","
                        + "\"isbn13\": \""+ ISBNA + "\","
                        + "\"price\": 10.99,"
                        + "\"numberinstock\": 5"
                        + "}";
                out.writeBytes(jsonInputString);
                out.flush();
            }

            int statusCode = conn.getResponseCode();
            System.out.println("Status Code:" + statusCode);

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

    public static void deleteItem(int id) {
        try {
            URL url = new URL("https://apichallenges.eviltester.com/simpleapi/items/" + id);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("DELETE");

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

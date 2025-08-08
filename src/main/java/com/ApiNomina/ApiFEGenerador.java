package com.ApiNomina;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import org.springframework.stereotype.Component;

@Component
public class ApiFEGenerador implements Runnable {
	//
    Thread hilo;

    //
    private String json;
    private String link;
    private String token;
    private String jsonresponse;
    
    
    @Override
    public void run() {

        System.out.println("Hilo ApiFEGenerador iniciando.");

        try {

            //
            String xJsonresponse = generarPeticionPagos(getJson(), getLink(), getToken());

            //
            setJsonresponse(xJsonresponse);

        } catch (MalformedURLException ex) { } finally {

            //
            System.out.println("Hilo ApiFEGenerador terminado.");

        }

    }
    
    
//    public String generarPeticionPagos(String json, String link, String token) throws MalformedURLException {
//        //genero url a partir del link enviado
//        try {
//        	
//        	System.out.println("json es " + json);
//        	System.out.println("link es " + link);
//        	System.out.println("token es " + token);
//        	
//            URL url = new URL(link);
//            HttpURLConnection con = (HttpURLConnection) url.openConnection();
//            //modifico mi conexion para para que cumpla los parametros post, utf-8 y que sea json
//            con.setRequestMethod("POST");
//            con.setRequestProperty("Content-Type", "application/json; utf-8");
//            con.setRequestProperty("Accept", "application/json");
//            con.setRequestProperty("Authorization", "Bearer " + token);
//            con.addRequestProperty("User-Agent", "Mozilla");
//            con.setDoOutput(true);
//            
//            //--
//            String jsonInputString = json;
//                       
//            //Genero convierto el json y recibo la respuesta
//            OutputStream os = con.getOutputStream();
//            byte[] input = jsonInputString.getBytes("utf-8");
//            os.write(input, 0, input.length);
//            BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"));
//            StringBuilder response = new StringBuilder();
//            String responseLine;
//            while ((responseLine = br.readLine()) != null) {
//                response.append(responseLine.trim());
//            }
//            
//            System.out.println(" response receive.. ");    
//            //retorno la respuesta
//            return (response.toString());
//        } catch (IOException e) {
//            System.out.println(e);
//            return "ERROR";
//        }
//    }
    
    
    public String generarPeticionPagos(String json, String link, String token) throws MalformedURLException {
        try {
            System.out.println("json es " + json);
            System.out.println("link es " + link);
            System.out.println("token es " + token);

            // Crea la URL y la conexión
            URL url = new URL(link);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json; utf-8");
            con.setRequestProperty("Accept", "application/json");
            con.setRequestProperty("Authorization", "Bearer " + token);
            con.addRequestProperty("User-Agent", "Mozilla");
            con.setDoOutput(true);

            // Escribe el JSON en el cuerpo de la solicitud
            try (OutputStream os = con.getOutputStream()) {
                byte[] input = json.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            // Obtén el código de respuesta HTTP
            int status = con.getResponseCode();
            InputStream inputStream;

            // Si la respuesta es exitosa (2xx), lee desde getInputStream(), si es error, desde getErrorStream()
            if (status >= 200 && status < 300) {
                inputStream = con.getInputStream();  // Respuesta exitosa
            } else {
                inputStream = con.getErrorStream();  // Error HTTP
            }

            // Lee la respuesta
            BufferedReader br = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
            StringBuilder response = new StringBuilder();
            String responseLine;
            while ((responseLine = br.readLine()) != null) {
                response.append(responseLine.trim());
            }

            System.out.println("Respuesta de la DIAN: " + response.toString());
            return response.toString();
        } catch (IOException e) {
            System.out.println("IOException al conectar con DIAN: " + e.getMessage());
            e.printStackTrace();
            return "ERROR";
        }
    }


    public static String generarPeticionGETPagosRecurrentes(String link, String apiLogin, String apiKey) throws MalformedURLException, IOException {
        //genero url a partir del link enviado

        URL url = new URL(link);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        //modifico mi conexion para para que cumpla los parametros post, utf-8 y que sea json
        con.setRequestMethod("GET");
        con.setRequestProperty("Content-Type", "application/json; utf-8");
        con.setRequestProperty("Accept", "application/json");
        //con.setRequestProperty("Authorization","Basic "+GeneradorBase64.stringBase64(apiLogin+":"+apiKey));
        con.setDoOutput(true);
        BufferedReader in = new BufferedReader(new InputStreamReader(
                con.getInputStream()));
        // Leyendo el resultado
        String linea = in.readLine();

        return linea;

    }


    public static String generarPeticionPOSTPagosRecurrentes(String json, String link, String apiLogin, String apiKey) throws MalformedURLException, IOException {
        //genero url a partir del link enviado

        URL url = new URL(link);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        //modifico mi conexion para para que cumpla los parametros post, utf-8 y que sea json
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json; utf-8");
        con.setRequestProperty("Accept", "application/json");
        //  con.setRequestProperty("Authorization","Basic "+GeneradorBase64.stringBase64(apiLogin+":"+apiKey));
        con.setDoOutput(true);
        String jsonInputString = json;
        //Genero convierto el json y recibo la respuesta
        OutputStream os = con.getOutputStream();
        byte[] input = jsonInputString.getBytes("utf-8");
        os.write(input, 0, input.length);
        BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"));
        StringBuilder response = new StringBuilder();
        String responseLine;
        while ((responseLine = br.readLine()) != null) {
            response.append(responseLine.trim());
        }
        //retorno la respuesta
        return (response.toString());

    }

    public static String generarPeticionDELETEPagosRecurrentes(String link, String apiLogin, String apiKey) throws MalformedURLException, IOException {
        //genero url a partir del link enviado

        URL url = new URL(link);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        //modifico mi conexion para para que cumpla los parametros post, utf-8 y que sea json
        con.setRequestMethod("DELETE");
        con.setRequestProperty("Content-Type", "application/json; utf-8");
        con.setRequestProperty("Accept", "application/json");
        // con.setRequestProperty("Authorization","Basic "+GeneradorBase64.stringBase64(apiLogin+":"+apiKey));
        con.setDoOutput(true);
        BufferedReader in = new BufferedReader(new InputStreamReader(
                con.getInputStream()));
        // Leyendo el resultado
        String linea;

        linea = in.readLine();
        System.out.println(linea);

        return linea;

    }

    public static String generarPeticionPUTPagosRecurrentes(String json, String link, String apiLogin, String apiKey) throws MalformedURLException, IOException {
        //genero url a partir del link enviado
        URL url = new URL(link);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        //modifico mi conexion para para que cumpla los parametros post, utf-8 y que sea json
        con.setRequestMethod("PUT");
        con.setRequestProperty("Content-Type", "application/json; utf-8");
        con.setRequestProperty("Accept", "application/json");
        //con.setRequestProperty("Authorization","Basic "+GeneradorBase64.stringBase64(apiLogin+":"+apiKey));
        con.setDoOutput(true);
        String jsonInputString = json;
        //Genero convierto el json y recibo la respuesta
        OutputStream os = con.getOutputStream();
        byte[] input = jsonInputString.getBytes("utf-8");
        os.write(input, 0, input.length);
        BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "utf-8"));
        StringBuilder response = new StringBuilder();
        String responseLine;
        while ((responseLine = br.readLine()) != null) {
            response.append(responseLine.trim());
        }
        //retorno la respuesta
        return (response.toString());
    }

    public String getJson() {
        return json;
    }

    public void setJson(String json) {
        this.json = json;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getJsonresponse() {
        return jsonresponse;
    }

    public void setJsonresponse(String jsonresponse) {
        this.jsonresponse = jsonresponse;
    }

}

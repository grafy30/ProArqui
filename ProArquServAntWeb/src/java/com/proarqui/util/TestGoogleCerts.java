package com.proarqui.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class TestGoogleCerts {

    public static void main(String[] args) {
        try {
            URL url = new URL("https://www.googleapis.com/oauth2/v3/certs");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(15000);
            conn.setRequestMethod("GET");

            int status = conn.getResponseCode();
            System.out.println("HTTP Status: " + status);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );

            String inputLine;
            StringBuilder content = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }

            in.close();
            conn.disconnect();

            System.out.println("Respuesta:");
            System.out.println(content.substring(0, Math.min(content.length(), 500)));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

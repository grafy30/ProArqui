package com.proarqui.util;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;

import java.util.Collections;

public class GoogleTokenVerifier {

    private static final String CLIENT_ID = "183989480001-82oluc7tp5mkatv05hg2f1tjhdtdhr3s.apps.googleusercontent.com";

    public static GoogleUserData verify(String idTokenString) throws Exception {
        System.out.println("===== GOOGLE TOKEN VERIFIER =====");
        System.out.println("CLIENT_ID usado: " + CLIENT_ID);
        System.out.println("Token null? " + (idTokenString == null));
        System.out.println("Token length: " + (idTokenString != null ? idTokenString.length() : 0));

        GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(
                new NetHttpTransport(),
                JacksonFactory.getDefaultInstance()
        )
                .setAudience(Collections.singletonList(CLIENT_ID))
                .build();

        GoogleIdToken idToken = verifier.verify(idTokenString);

        System.out.println("idToken es null? " + (idToken == null));

        if (idToken == null) {
            return null;
        }

        GoogleIdToken.Payload payload = idToken.getPayload();

        System.out.println("Payload email: " + payload.getEmail());
        System.out.println("Payload subject: " + payload.getSubject());
        System.out.println("Payload audience: " + payload.getAudience());
        System.out.println("Payload issuer: " + payload.getIssuer());

        String googleId = payload.getSubject();
        String email = payload.getEmail();
        String nombre = (String) payload.get("name");
        String fotoUrl = (String) payload.get("picture");

        return new GoogleUserData(googleId, email, nombre, fotoUrl);
    }

    public static class GoogleUserData {

        private final String googleId;
        private final String email;
        private final String nombre;
        private final String fotoUrl;

        public GoogleUserData(String googleId, String email, String nombre, String fotoUrl) {
            this.googleId = googleId;
            this.email = email;
            this.nombre = nombre;
            this.fotoUrl = fotoUrl;
        }

        public String getGoogleId() {
            return googleId;
        }

        public String getEmail() {
            return email;
        }

        public String getNombre() {
            return nombre;
        }

        public String getFotoUrl() {
            return fotoUrl;
        }
    }
}

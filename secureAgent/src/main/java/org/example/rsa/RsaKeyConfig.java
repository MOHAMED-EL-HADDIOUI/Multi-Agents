package org.example.rsa;

import java.util.Base64;

/** Loads RSA key material from local process environment variables. */
public final class RsaKeyConfig {
    private RsaKeyConfig() {}

    public static String requirePublicKeyBase64() {
        return requireBase64("AGENT_RSA_PUBLIC_KEY_B64");
    }

    public static String requirePrivateKeyBase64() {
        return requireBase64("AGENT_RSA_PRIVATE_KEY_B64");
    }

    private static String requireBase64(String name) {
        String encoded = System.getenv(name);
        if (encoded == null || encoded.isBlank()) {
            throw new IllegalStateException(name + " must be set in the local environment.");
        }
        try {
            Base64.getDecoder().decode(encoded.trim());
        } catch (IllegalArgumentException ex) {
            throw new IllegalStateException(name + " must contain valid Base64.", ex);
        }
        return encoded.trim();
    }
}

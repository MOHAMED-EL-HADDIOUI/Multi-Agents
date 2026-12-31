package org.example.aes;

import java.util.Base64;

/** Loads the shared AES key from the local process environment. */
public final class CryptoConfig {
    private CryptoConfig() {}

    public static byte[] requireAesKey() {
        String encoded = System.getenv("AGENT_AES_KEY_B64");
        if (encoded == null || encoded.isBlank()) {
            throw new IllegalStateException("AGENT_AES_KEY_B64 must be set for both AES agents.");
        }

        final byte[] key;
        try {
            key = Base64.getDecoder().decode(encoded.trim());
        } catch (IllegalArgumentException ex) {
            throw new IllegalStateException("AGENT_AES_KEY_B64 must contain valid Base64.", ex);
        }

        if (key.length != 16 && key.length != 24 && key.length != 32) {
            throw new IllegalStateException("AGENT_AES_KEY_B64 must decode to 16, 24, or 32 bytes.");
        }
        return key;
    }
}

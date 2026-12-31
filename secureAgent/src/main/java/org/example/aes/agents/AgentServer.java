package org.example.aes.agents;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;

public class AgentServer extends Agent {
    private static final int GCM_IV_BYTES = 12;
    private static final int GCM_TAG_BITS = 128;
    private static final int GCM_TAG_BYTES = GCM_TAG_BITS / 8;

    @Override
    protected void setup() {
        byte[] key = (byte[]) getArguments()[0];
        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {
                ACLMessage message = receive();
                if (message == null) {
                    block();
                    return;
                }

                try {
                    byte[] payload = Base64.getDecoder().decode(message.getContent());
                    if (payload.length < GCM_IV_BYTES + GCM_TAG_BYTES) {
                        throw new IllegalArgumentException("Encrypted payload is too short.");
                    }

                    byte[] iv = Arrays.copyOfRange(payload, 0, GCM_IV_BYTES);
                    byte[] ciphertext = Arrays.copyOfRange(payload, GCM_IV_BYTES, payload.length);
                    SecretKey secretKey = new SecretKeySpec(key, "AES");

                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(Cipher.DECRYPT_MODE, secretKey, new GCMParameterSpec(GCM_TAG_BITS, iv));
                    byte[] plaintext = cipher.doFinal(ciphertext);
                    System.out.println(new String(plaintext, StandardCharsets.UTF_8));
                } catch (Exception e) {
                    System.err.println("Could not authenticate/decrypt the agent message: " + e.getMessage());
                }
            }
        });
    }
}

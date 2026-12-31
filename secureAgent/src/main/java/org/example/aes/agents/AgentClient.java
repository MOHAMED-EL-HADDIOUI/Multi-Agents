package org.example.aes.agents;

import jade.core.AID;
import jade.core.Agent;
import jade.core.behaviours.OneShotBehaviour;
import jade.lang.acl.ACLMessage;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

public class AgentClient extends Agent {
    private static final int GCM_IV_BYTES = 12;
    private static final int GCM_TAG_BITS = 128;

    @Override
    protected void setup() {
        String messageText = "hi fro enset";
        byte[] key = (byte[]) getArguments()[0];

        addBehaviour(new OneShotBehaviour() {
            @Override
            public void action() {
                try {
                    SecretKey secretKey = new SecretKeySpec(key, "AES");
                    byte[] iv = new byte[GCM_IV_BYTES];
                    new SecureRandom().nextBytes(iv);

                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(Cipher.ENCRYPT_MODE, secretKey, new GCMParameterSpec(GCM_TAG_BITS, iv));
                    byte[] ciphertext = cipher.doFinal(messageText.getBytes(StandardCharsets.UTF_8));

                    // Transmit nonce || ciphertext (which includes the GCM authentication tag).
                    byte[] payload = ByteBuffer.allocate(iv.length + ciphertext.length)
                        .put(iv)
                        .put(ciphertext)
                        .array();

                    ACLMessage aclMessage = new ACLMessage(ACLMessage.INFORM);
                    aclMessage.setContent(Base64.getEncoder().encodeToString(payload));
                    aclMessage.addReceiver(new AID("server", AID.ISLOCALNAME));
                    send(aclMessage);
                } catch (Exception e) {
                    System.err.println("Could not encrypt the agent message: " + e.getMessage());
                }
            }
        });
    }
}

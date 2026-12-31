package org.example.rsa;

import java.security.*;
import java.util.Base64;

public class GenerateRsaKeys {
    public static void main(String[] args) throws NoSuchAlgorithmException {
        KeyPairGenerator keyPairGenerator=KeyPairGenerator.getInstance("RSA");
        // Use a modern minimum key size for this educational example.
        keyPairGenerator.initialize(2048);
        KeyPair keyPair=keyPairGenerator.generateKeyPair();
        PrivateKey privateKey=keyPair.getPrivate();
        PublicKey publicKey=keyPair.getPublic();
        String encodePRK= Base64.getEncoder().encodeToString(privateKey.getEncoded());
        String encodePbK= Base64.getEncoder().encodeToString(publicKey.getEncoded());
        System.err.println("WARNING: Keep the private key out of source control and share it only through a secure secret channel.");
        System.out.println("**********private*********");
        System.out.println(encodePRK);
        System.out.println("*********public**********");
        System.out.println(encodePbK);
        System.out.println("*******************");
    }
}

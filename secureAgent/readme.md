# Secure Communication between Agents

## Description

Secure communication between agents using JADE (Java Agent Development Framework) 4.5.0
RSA encryption algorithm is used to encrypt messages between agents.
AES encryption algorithm is used to encrypt messages between agents.

## Technologies Used

- Java 8
- JADE (Java Agent Development Framework) 4.5.0

## Table of Contents

- Secure communication using RSA
- Secure communication using AES

## Secure communication using RSA

The JADE client encrypts the message with the RSA public key and the server decrypts it with the matching private key.

### Key handling

- Generate a fresh key pair with `org.example.rsa.GenerateRsaKeys`. The generator now uses 2048-bit RSA.
- The client launcher reads `AGENT_RSA_PUBLIC_KEY_B64`.
- The server launcher reads `AGENT_RSA_PRIVATE_KEY_B64`.
- Keep the private key in a local secret store or process environment. Never paste it into Java source, README files, or commits.

Set the two environment variables in the corresponding client/server launch environments. The values are the Base64 strings printed by the key generator. Do not share or commit the private value.

The sample uses environment variables rather than a pre-generated key pair, so each installation can use its own key pair.

## Secure communication between two agents using AES

This example uses authenticated AES-GCM rather than the unauthenticated default AES/ECB mode.

### Key handling

Generate a 256-bit key locally:

```bash
openssl rand -base64 32
```

Set the resulting Base64 value as `AGENT_AES_KEY_B64` in both the client and server process environments. The launchers reject missing, malformed, or incorrectly sized keys. Do not commit a populated environment file or reuse this demonstration key for another application.

### Message protection

- AES-GCM uses a fresh 96-bit nonce for each message.
- The 128-bit authentication tag is verified during decryption.
- The message sent between agents contains the nonce followed by the authenticated ciphertext, encoded as Base64.
- Both processes must receive the same AES key through a secure, out-of-band channel.

This remains an educational JADE example. Real deployments also need an authenticated key-distribution mechanism and operational key rotation.

## Demo

<center><img src="demo/1.png"></center>
<center><img src="demo/2.png"></center>
<center><img src="demo/3.png"></center>
## WHO

This project was created by [Abderrahmane Ettounani].

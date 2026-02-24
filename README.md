# Secure Chat
A secure client-server chat application where clients can send messages to the server (and optionally to each other), using TLS/SSL, RSA key exchange, and practicing OpenSSL-generated certificates. The project is realistic, covering real-world TLS/SSL usage.
The project should be implemented in Java.

## Tasks
### Task 1 - BASIC TLS Client-Server Connection
**Goal:**
Create a client and server that talk to each other over TLS using self-signed certificates. Messages are simple text.

**Learning Objectives**
1. Generate a self-signed certificate using OpenSSL.
2. Use Java’s SSLSocket and SSLServerSocket.
3. Understand TLS handshake and secure channel creation.

### Task 2 – RSA Encrypted Session Keys
**Goal:**
Implement RSA key exchange for a session key, then use that session key for symmetric message encryption (like AES).

**Learning Objectives**
1. Generate RSA key pairs in Java or with OpenSSL.
2. Encrypt session key with server’s public key.
3. Decrypt on server using private key.
4. Use the session key for actual message encryption.

### Task 3 – Multi-Client Chat with Message Signing
**Goal:**Add multiple clients and digital signatures for messages.

**Learning Objectives**
1. Handle multiple clients (multithreaded server).
2. Implement message signing with RSA private keys.
3. Clients verify messages with sender’s public key.
4. Optional: log chat messages securely with integrity check.

## Requirements Details
### Chat UI Concept
Text-based UI in the console (terminal/command prompt) is enough.
Each client runs in its own terminal window.
Messages appear like this:
- [Server] Welcome to SecureChat!
- [Client1] Hello everyone!
- [Client2] Hi Client1!
Input is just typing a message and pressing Enter.

Prefix your name or ID to messages, e.g., [Alice] Hi!.

### Desktop / Laptop Focus
- Is designed to run on desktop or laptop computers (Windows, macOS, Linux). 
- You run the server in one terminal, clients in separate terminals. 
- TLS and RSA encryption all work locally or over a LAN.

### Recommended UI Approach for this Project
Console-based chat window:

- Shows messages in chronological order.
- Shows sender name or ID.
- Prompts for message input.
- Optional extra feature: Show if a message is verified via digital signature.

## How to Run - TODO
### Generating Certificates
### Run Server
### Run Client
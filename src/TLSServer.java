/**
Hosts the server, accepting TLS connections
 **/
public class TLSServer {
    /**
     * Initialises the SSL context for the server.
     * Loads the server keystore and sets upt the TLS connection
     */
    public static void initialiseSSLContext(){
        //TODO: load server.12 keystore
        //TODO: set up SSL context with TLS protocol
    }

    /**
     * Starts the TLS server socket on a given port
     * Listens for client connections
     */
    public static void startServer(){
        //TODO: Create SSLServerSocket
        //TODO: Accept client connections
        //TODO: Pass each client socket to handleClient Connection
    }

    /**
     * Handles communication with a single client
     * Reads incoming messages and sends responses
     */
    public static void handleClientConnection(/*socket or streams*/){
        //TODO: Read message from client
        //TODO: send responses
    }

    /**
     * Logs server activity
     * Simple method to print events/messages
     * @param message server activity
     */
    private static void log(String message){
        System.out.println("[Server]" + message);
    }

}

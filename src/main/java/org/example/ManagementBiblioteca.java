package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.*;

public class ManagementBiblioteca {
    private static final String DB_URL = "jdbc:h2:mem:library_db;MODE=PostgreSQL;DB_CLOSE_DELAY=-1";
    private static final String DB_USER = "sa";
    private static final String DB_PASSWORD = "";
    private static final int PORT = 8080;

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public static void initializareBazaDate() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {

            stmt.execute("CREATE TABLE IF NOT EXISTS carti (id SERIAL PRIMARY KEY, titlu VARCHAR(255), autor VARCHAR(255), nr_pagini INT)");
            stmt.execute("CREATE TABLE IF NOT EXISTS clienti (id SERIAL PRIMARY KEY, nume VARCHAR(255), email VARCHAR(255))");

            stmt.execute("CREATE TABLE IF NOT EXISTS imprumuturi (client_id INT, carte_id INT, FOREIGN KEY (client_id) REFERENCES clienti(id), FOREIGN KEY (carte_id) REFERENCES carti(id))");

            System.out.println("[DB] Tabelele au fost create cu succes (PostgreSQL dialect).");

            // Salvare inițială: 3 cărți (cu număr de pagini) și 2 clienți
            salveazaCarte(new Carte(0, "Identitatea Virtuala", "Mircea Eliade", 240), conn);
            salveazaCarte(new Carte(0, "Algoritmi Genetici in Actiune", "D. Dumitrescu", 350), conn);
            salveazaCarte(new Carte(0, "Macroeconomie Avansata", "Olivier Blanchard", 520), conn);

            salveazaClient(new Client(0, "Andrei Popescu", "andrei@stud.ro"), conn);
            salveazaClient(new Client(0, "Elena Vasilescu", "elena@stud.ro"), conn);

            // Populare tabelă de legătură (Many-to-Many)
            stmt.execute("INSERT INTO imprumuturi VALUES (1, 1)");
            stmt.execute("INSERT INTO imprumuturi VALUES (1, 2)");
            stmt.execute("INSERT INTO imprumuturi VALUES (2, 2)");

            System.out.println("[DB] Datele initiale au fost inserate.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static synchronized void salveazaCarte(Carte carte, Connection conn) throws SQLException {
        String sql = "INSERT INTO carti (titlu, autor, nr_pagini) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, carte.getTitlu());
            pstmt.setString(2, carte.getAutor());
            pstmt.setInt(3, carte.getNrPagini());
            pstmt.executeUpdate();
        }
    }

    public static void salveazaClient(Client client, Connection conn) throws SQLException {
        String sql = "INSERT INTO clienti (nume, email) VALUES (?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, client.getNume());
            pstmt.setString(2, client.getEmail());
            pstmt.executeUpdate();
        }
    }

    public static void afiseazaStareBazaDate() {
        System.out.println("\n--- STARE ACTUALA BAZA DE DATE ---");
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            ResultSet rsCarti = stmt.executeQuery("SELECT * FROM carti");
            System.out.println("Carti disponibile:");
            while(rsCarti.next()) {
                System.out.printf("  ID: %d | Titlu: %s | Autor: %s | Pagini: %d\n",
                        rsCarti.getInt("id"), rsCarti.getString("titlu"), rsCarti.getString("autor"), rsCarti.getInt("nr_pagini"));
            }

            ResultSet rsClienti = stmt.executeQuery("SELECT * FROM clienti");
            System.out.println("Clienti inregistrati:");
            while(rsClienti.next()) {
                System.out.printf("  ID: %d | Nume: %s | Email: %s\n", rsClienti.getInt("id"), rsClienti.getString("nume"), rsClienti.getString("email"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("----------------------------------\n");
    }

    // ==========================================
    // 3. SERVERUL TCP
    // ==========================================
    public static void pornesteServer() {
        Thread serverThread = new Thread(() -> {
            try (ServerSocket serverSocket = new ServerSocket(PORT)) {
                System.out.println("[Server] Serverul TCP a pornit pe portul " + PORT + ".");

                while (true) {
                    try (Socket clientSocket = serverSocket.accept();
                         BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                         PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {

                        String linieCodificata = in.readLine();
                        if (linieCodificata != null && linieCodificata.startsWith("ADD_BOOK")) {
                            // Format nou primit: ADD_BOOK;Titlu;Autor;NrPagini
                            String[] parti = linieCodificata.split(";");
                            if (parti.length == 4) {
                                String titlu = parti[1];
                                String autor = parti[2];
                                int nrPagini = Integer.parseInt(parti[3]);

                                try (Connection conn = getConnection()) {
                                    salveazaCarte(new Carte(0, titlu, autor, nrPagini), conn);
                                    out.println("SUCCESS: Cartea '" + titlu + "' (" + nrPagini + " pag) a fost adaugata.");
                                } catch (SQLException e) {
                                    out.println("ERROR: Eroare la salvarea in baza de date.");
                                }
                            } else {
                                out.println("ERROR: Format invalid. Folositi: ADD_BOOK;Titlu;Autor;NrPagini");
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("[Server] Eroare la procesarea cererii: " + e.getMessage());
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
        serverThread.setDaemon(true);
        serverThread.start();
    }

    // ==========================================
    // 4. CLIENTUL TCP
    // ==========================================
    public static void trimiteCartePrinTCP(String titlu, String autor, int nrPagini) {
        System.out.println("[Client TCP] Trimit o carte noua...");
        try (Socket socket = new Socket("localhost", PORT);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            // Adăugat câmpul nrPagini în mesajul trimis prin protocolul text simplu
            out.println("ADD_BOOK;" + titlu + ";" + autor + ";" + nrPagini);

            String raspuns = in.readLine();
            System.out.println("[Client TCP] Raspuns: " + raspuns);

        } catch (IOException e) {
            System.err.println("[Client TCP] Eroare: " + e.getMessage());
        }
    }

    // ==========================================
    // 5. METODA MAIN
    // ==========================================
    public static void main(String[] args) {
        initializareBazaDate();
        afiseazaStareBazaDate();

        pornesteServer();

        try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        // Clientul TCP trimite acum și numărul de pagini (ex: 412)
        trimiteCartePrinTCP("Curs Practic Java Core", "Java Expert", 412);

        try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        afiseazaStareBazaDate();
    }
}

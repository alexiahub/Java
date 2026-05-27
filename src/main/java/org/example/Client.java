package org.example;

public class Client {
    private int id;
    private String nume;
    private String email;

    public Client(int id, String nume, String email) {
        this.id = id;
        this.nume = nume;
        this.email = email;
    }

    public int getId() { return id; }
    public String getNume() { return nume; }
    public String getEmail() { return email; }
}

package org.example;

public class Carte {
    private int id;
    private String titlu;
    private String autor;
    private int nrPagini; // Câmpul nou adăugat

    public Carte(int id, String titlu, String autor, int nrPagini) {
        this.id = id;
        this.titlu = titlu;
        this.autor = autor;
        this.nrPagini = nrPagini;
    }

    public int getId() { return id; }
    public String getTitlu() { return titlu; }
    public String getAutor() { return autor; }
    public int getNrPagini() { return nrPagini; }

}

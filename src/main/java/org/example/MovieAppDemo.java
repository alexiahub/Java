package org.example;

import java.sql.*;
import org.h2.tools.Server;

public class MovieAppDemo {
    private static final String URL ="jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD ="";

    public static void main(String[] args) {
        try {
            Server webServer = Server.createWebServer("-webPort", "8082", "-tcpAllowOthers").start();
            System.out.println("H2 Console started at: http://localhost:8082");

            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
                createTable(connection);
                insertMovie(connection, "Inception", "Sci-fi", 2010);
                insertMovie(connection, "Titanic", "Drama", 1997);
                insertMovie(connection, "Avatar", "Fantacy", 2009);

                System.out.println("\n=== ALL MOVIES ===");
                printAllMovies(connection);

                updateMovie(connection, 2, "Romance");
                System.out.println("\n=== AFTER UPDATE ===");
                printAllMovies(connection);

                deleteMovie(connection, 1);
                System.out.println("\n=== AFTER DELETE ===");
                printAllMovies(connection);

                System.out.println("\nPress ENTER to exist...");
                System.in.read();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //CREATE
    private static void createTable(Connection connection)
        throws SQLException
    {
        String sql = """
            CREATE TABLE movies (
                id INT AUTO_INCREMENT PRIMARY KEY,
                title VARCHAR(100),
                genre VARCHAR(50),
                release_year INT
            )
            """;
        try(Statement st = connection.createStatement())
        {
            st.execute(sql);
        }
    }

    //INSERT
    private static void insertMovie(Connection connection, String title, String genre, int release_year)
        throws SQLException
    {
        String sql = "INSERT INTO movies (title, genre, release_year) VALUES (?,?,?)";
        try(PreparedStatement ps = connection.prepareStatement(sql))
        {
            ps.setString(1,title);
            ps.setString(2,genre);
            ps.setInt(3,release_year);
            ps.executeUpdate();
        }
    }

    //READ
    private static void printAllMovies(Connection connection)
        throws SQLException{
        String sql = "SELECT * FROM movies";
        try(PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery())
        {
            while(rs.next())
            {
                System.out.println(
                        rs.getInt("ID") + " | " +
                        rs.getString("TITLE")+" | "+
                        rs.getString("GENRE") + " | " +
                        rs.getInt("RELEASE_YEAR")
                );
            }
        }
    }

    //UPDATE
    private static void updateMovie(Connection connection,int id, String newGenre)
        throws SQLException
    {
        String sql = "UPDATE movies SET genre = ? where id = ?";
        try(PreparedStatement ps = connection.prepareStatement(sql))
        {
            ps.setString(1,newGenre);
            ps.setInt(2,id);
            ps.executeUpdate();
        }
    }

    //DELETE
    private static void deleteMovie(Connection connection, int id)
        throws SQLException{
        String sql = "DELETE FROM movies WHERE id = ?";

        try(PreparedStatement ps = connection.prepareStatement(sql))
        {
            ps.setInt(1,id);
            ps.executeUpdate();
        }
    }
}

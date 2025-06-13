import java.sql.*;

public class Conectare {
    private static Conectare instanta;
    private Connection c;
    private Statement stmt;

    private Conectare() {
        try {
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/epensii", "root", "");
            stmt = c.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
        } catch (SQLException e) {
            System.out.println("exceptie din conexiune: " + e.getMessage());
        }
    }

    public Statement getStatement() {
        return stmt;
    }

    public void inchide() {
        try {
            stmt.close();
            c.close();
        } catch (SQLException e) {
            System.out.println("exceptie din inchidere conexiune: " + e.getMessage());
        }
    }

    public static Conectare getInstanta() {
        if (instanta == null) instanta = new Conectare();
        return instanta;
    }
}

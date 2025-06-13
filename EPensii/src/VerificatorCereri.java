import java.sql.ResultSet;
import java.sql.SQLException;

public class VerificatorCereri extends Thread {

    // Rulează periodic și afișează în consolă numărul cererilor admise și respinse
    public void run() {
        while (true) {
            int admise = numarCereri("Admis");
            int respinse = numarCereri("Respins");
            System.out.println("Status cereri - Admisi: " + admise + ", Respinsi: " + respinse);
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                System.out.println("Verificator întrerupt.");
            }
        }
    }
    // Execută o interogare SQL pentru a număra cererile în funcție de status
    private int numarCereri(String status) {
        try {
            var stmt = Conectare.getInstanta().getStatement();
            ResultSet rs = stmt.executeQuery(
                    "SELECT COUNT(*) FROM cereripensie WHERE Status = \"" + status + "\""
            );
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.out.println("Eroare în VerificatorCereri: " + e.getMessage());
        }
        return 0;
    }
}

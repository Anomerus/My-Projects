import java.sql.*;
import java.util.ArrayList;

public class ManagerCereri {

    private static Conectare c = Conectare.getInstanta();

    // Insereaza o cerere tip Varsta in baza de date
    public static boolean memoreazaCerere(String nume, String prenume, String adresa, String tipPensie,
                                          int varsta, int stagiu, String sex, String numarInregistrare, String status) {
        String sql = "INSERT INTO cereripensie (Nume, Prenume, Adresa, TipPensie, Varsta, Stagiu, Sex, NumarInregistrare, Status) " +
                "VALUES (\"" + nume + "\", \"" + prenume + "\", \"" + adresa + "\", \"" + tipPensie + "\", " +
                varsta + ", " + stagiu + ", \"" + sex + "\", \"" + numarInregistrare + "\", \"" + status + "\")";
        return executeUpdate(sql, "memoreazaCerere");
    }

    // Insereaza cerere de invaliditate
    public static boolean memoreazaCerereInvaliditate(String nume, String prenume, String adresa, String tipPensie,
                                                      int varsta, int stagiu, String sex, String numarInregistrare,
                                                      int gradInvaliditate, String status) {
        String sql = "INSERT INTO cereripensie (Nume, Prenume, Adresa, TipPensie, Varsta, Stagiu, Sex, NumarInregistrare, GradInvaliditate, Status) " +
                "VALUES (\"" + nume + "\", \"" + prenume + "\", \"" + adresa + "\", \"" + tipPensie + "\", " +
                varsta + ", " + stagiu + ", \"" + sex + "\", \"" + numarInregistrare + "\", " + gradInvaliditate + ", \"" + status + "\")";
        return executeUpdate(sql, "memoreazaCerereInvaliditate");
    }

    // Insereaza cerere pentru pensie de urmaș (cu nr urmași si cupon)
    public static boolean memoreazaCerereUrmas(String nume, String prenume, String adresa, String tipPensie,
                                               String sex, String numarInregistrare, int nrUrmasi,
                                               double cupon, String status) {
        String sql = "INSERT INTO cereripensie (Nume, Prenume, Adresa, TipPensie, Varsta, Stagiu, Sex, NumarInregistrare, NrUrmasi, Cupon, Status) " +
                "VALUES (\"" + nume + "\", \"" + prenume + "\", \"" + adresa + "\", \"" + tipPensie + "\", 0, 0, \"" +
                sex + "\", \"" + numarInregistrare + "\", " + nrUrmasi + ", " + cupon + ", \"" + status + "\")";
        return executeUpdate(sql, "memoreazaCerereUrmas");
    }

    // Actualizeaza pensia calculata si data plații pentru o cerere
    public static boolean actualizeazaPensie(String numarInregistrare, double valoarePensie, String dataPlata) {
        String sql = "UPDATE cereripensie SET ValoarePensie = " + valoarePensie + ", DataPlata = \"" + dataPlata + "\"" +
                " WHERE NumarInregistrare = \"" + numarInregistrare + "\"";
        return executeUpdate(sql, "actualizeazaPensie");
    }

    // Actualizeaza statusul unei cereri (Admis/Respins)
    public static boolean updateStatus(String numarInregistrare, String nouStatus) {
        String sql = "UPDATE cereripensie SET Status = \"" + nouStatus + "\" WHERE NumarInregistrare = \"" + numarInregistrare + "\"";
        return executeUpdate(sql, "updateStatus");
    }

    // Actualizeaza campul NumarDecizie pentru o cerere existenta, identificata dupa numarul de inregistrare.
    // Returneaza true daca actualizarea a reusit, false in caz de eroare.

    public static boolean updateNumarDecizie(String numarInregistrare, String numarDecizie) {
        String sql = "UPDATE cereripensie SET NumarDecizie = \"" + numarDecizie + "\" WHERE NumarInregistrare = \"" + numarInregistrare + "\"";
        return executeUpdate(sql, "updateNumarDecizie");
    }


    // Actualizeaza sex, varsta si stagiu in baza de date (folosit la validare manuala)
    public static void updateDateCerere(String nrInregistrare, String sex, int varsta, int stagiu) {
        String sql = "UPDATE cereripensie SET Sex = \"" + sex + "\", Varsta = " + varsta + ", Stagiu = " + stagiu +
                " WHERE NumarInregistrare = \"" + nrInregistrare + "\"";
        executeUpdate(sql, "updateDateCerere");

    }

    // Seteaza numarul deciziei dupa calculul pensiei
    public static boolean seteazaNumarDecizie(String numarInregistrare, String numarDecizie) {
        String sql = "UPDATE cereripensie SET NumarDecizie = \"" + numarDecizie +
                "\" WHERE NumarInregistrare = \"" + numarInregistrare + "\"";
        return executeUpdate(sql, "seteazaNumarDecizie");
    }

    // Valideaza dosar pentru pensie de limita de varsta, returneaza noul status
    public static String valideazaDosarLimitaVarsta(String numarInregistrare, String sex, int varsta, int stagiu) {
        boolean eligibil = (sex.equalsIgnoreCase("F") && varsta >= 60 && stagiu >= 30) ||
                (sex.equalsIgnoreCase("M") && varsta >= 65 && stagiu >= 35);
        String statusNou = eligibil ? "Admis" : "Respins";
        updateStatus(numarInregistrare, statusNou);
        return statusNou;
    }

    // Valideaza dosar pentru pensie de invaliditate
    public static String valideazaDosarInvaliditate(String numarInregistrare, int varsta, int stagiu) {
        boolean eligibil = false;
        if (varsta < 25 && stagiu >= 5) eligibil = true;
        else if (varsta <= 31 && stagiu >= 8) eligibil = true;
        else if (varsta <= 37 && stagiu >= 11) eligibil = true;
        else if (varsta <= 43 && stagiu >= 14) eligibil = true;
        else if (varsta <= 49 && stagiu >= 18) eligibil = true;
        else if (varsta <= 55 && stagiu >= 22) eligibil = true;
        else if (varsta > 55 && stagiu >= 25) eligibil = true;

        String statusNou = eligibil ? "Admis" : "Respins";
        updateStatus(numarInregistrare, statusNou);
        return statusNou;
    }

    // Metoda generala de execuție pentru interogari UPDATE/INSERT/DELETE.
    // Primeste SQL-ul si numele sursei pentru diagnosticare in caz de eroare.
    private static boolean executeUpdate(String sql, String sursa) {
        try {
            Statement stmt = c.getStatement();
            stmt.executeUpdate(sql);
            return true;
        } catch (SQLException e) {
            System.out.println("Exceptie din " + sursa + ": " + e.getMessage());
            return false;
        }
    }

    // Returneaza lista tuturor cererilor (pentru vizualizare in UI)

    public static ArrayList<Cerere> getToateCererile() {
        ArrayList<Cerere> lista = new ArrayList<>();
        Statement stmt = Conectare.getInstanta().getStatement();
        String comanda = "SELECT * FROM cereripensie";

        try {
            ResultSet rs = stmt.executeQuery(comanda);
            while (rs.next()) {
                Cerere c = new Cerere(
                        rs.getInt("ID"),
                        rs.getString("Nume"),
                        rs.getString("Prenume"),
                        rs.getString("Adresa"),
                        rs.getString("TipPensie"),
                        rs.getInt("Varsta"),
                        rs.getInt("Stagiu"),
                        rs.getString("Sex"),
                        (Integer) rs.getObject("GradInvaliditate"),
                        (Integer) rs.getObject("NrUrmasi"),
                        (Double) rs.getObject("Cupon"),
                        rs.getString("NumarInregistrare"),
                        rs.getString("Status"),
                        (Double) rs.getObject("ValoarePensie"),
                        rs.getString("DataPlata"),
                        rs.getString("NumarDecizie")
                );
                lista.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Eroare în getToateCererile: " + e.getMessage());
        }

        return lista;
    }
}

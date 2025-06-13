import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class VizualizareCereriFrame extends JFrame {

    public VizualizareCereriFrame() {
        setTitle("Cereri Înregistrate");
        setSize(900, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] coloane = {
                "ID", "Nume", "Prenume", "Adresa", "TipPensie", "Varsta", "Stagiu",
                "Sex", "GradInvaliditate", "NrUrmasi", "Cupon", "NumarInregistrare",
                "Status", "ValoarePensie", "DataPlata", "NumarDecizie"
        };


        DefaultTableModel model = new DefaultTableModel(coloane, 0);
        JTable tabela = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tabela);
        add(scrollPane, BorderLayout.CENTER);

        try {
            Statement stmt = Conectare.getInstanta().getStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM cereripensie");

            while (rs.next()) {
                Object[] rand = {
                        rs.getInt("ID"),
                        rs.getString("Nume"),
                        rs.getString("Prenume"),
                        rs.getString("Adresa"),
                        rs.getString("TipPensie"),
                        rs.getInt("Varsta"),
                        rs.getInt("Stagiu"),
                        rs.getString("Sex"),
                        rs.getObject("GradInvaliditate"),
                        rs.getObject("NrUrmasi"),
                        rs.getObject("Cupon"),
                        rs.getString("NumarInregistrare"),
                        rs.getString("Status"),
                        rs.getObject("ValoarePensie"),
                        rs.getObject("DataPlata"),
                        rs.getString("NumarDecizie")
                };
                model.addRow(rand);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Eroare la citirea din DB: " + e.getMessage());
        }
    }
}

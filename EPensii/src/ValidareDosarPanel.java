import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ValidareDosarPanel extends JPanel {
    private JTextField tfNrInregistrare, tfSex, tfVarsta, tfStagiu, tfGradInvaliditate, tfNrUrmasi;
    private JLabel lblStatus;
    private JButton btnCauta, btnValideaza;
    private JPanel panelDetalii;
    private String tipPensieCurent;

    public ValidareDosarPanel() {
        setLayout(new BorderLayout());

        JPanel panelCautare = new JPanel(new GridLayout(2, 2, 10, 8));
        tfNrInregistrare = new JTextField();
        btnCauta = new JButton("Cauta cererea");
        panelCautare.add(new JLabel("Nr. Inregistrare:"));
        panelCautare.add(tfNrInregistrare);
        panelCautare.add(btnCauta);

        add(panelCautare, BorderLayout.NORTH);

        panelDetalii = new JPanel(new GridLayout(7, 2, 10, 8));
        tfSex = new JTextField();
        tfVarsta = new JTextField();
        tfStagiu = new JTextField();
        tfGradInvaliditate = new JTextField();
        tfNrUrmasi = new JTextField();
        lblStatus = new JLabel("Status: --");
        btnValideaza = new JButton("Valideaza dosar");

        panelDetalii.add(new JLabel("Sex (M/F):")); panelDetalii.add(tfSex);
        panelDetalii.add(new JLabel("Varsta:")); panelDetalii.add(tfVarsta);
        panelDetalii.add(new JLabel("Stagiu cotizare (ani):")); panelDetalii.add(tfStagiu);
        panelDetalii.add(new JLabel("Grad invaliditate (1-3):")); panelDetalii.add(tfGradInvaliditate);
        panelDetalii.add(new JLabel("Nr urmasi:")); panelDetalii.add(tfNrUrmasi);
        panelDetalii.add(lblStatus); panelDetalii.add(new JLabel(""));
        panelDetalii.add(btnValideaza); panelDetalii.add(new JLabel(""));

        panelDetalii.setVisible(false);
        add(panelDetalii, BorderLayout.CENTER);

        btnCauta.addActionListener(e -> cautaCerere());
        btnValideaza.addActionListener(e -> valideazaDosar());
    }

    // Cauta o cerere in baza de date si afișeaza datele în UI

    private void cautaCerere() {
        String nr = tfNrInregistrare.getText().trim();
        if (nr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Introduceti numarul de inregistrare!");
            return;
        }

        try {
            var stmt = Conectare.getInstanta().getStatement();
            var rs = stmt.executeQuery("SELECT * FROM cereripensie WHERE NumarInregistrare = \"" + nr + "\"");

            if (rs.next()) {
                tfSex.setText(rs.getString("Sex"));
                tfVarsta.setText(String.valueOf(rs.getInt("Varsta")));
                tfStagiu.setText(String.valueOf(rs.getInt("Stagiu")));
                tfGradInvaliditate.setText(String.valueOf(rs.getObject("GradInvaliditate")));
                tfNrUrmasi.setText(String.valueOf(rs.getObject("NrUrmasi")));
                lblStatus.setText("Status: " + rs.getString("Status"));
                tipPensieCurent = rs.getString("TipPensie");

                tfGradInvaliditate.setVisible(tipPensieCurent.toLowerCase().contains("invalid"));
                panelDetalii.getComponent(6).setVisible(tipPensieCurent.toLowerCase().contains("invalid"));

                tfNrUrmasi.setVisible(tipPensieCurent.toLowerCase().contains("urmas"));
                panelDetalii.getComponent(8).setVisible(tipPensieCurent.toLowerCase().contains("urmas"));

                panelDetalii.setVisible(true);
                revalidate();
            } else {
                JOptionPane.showMessageDialog(this, "Cererea nu există!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Eroare la interogare DB!");
        }
    }
    // Verifica daca cererea indeplinește condițiile si actualizeaza statusul
    private void valideazaDosar() {
        String nr = tfNrInregistrare.getText().trim();
        String sex = tfSex.getText().trim();
        int varsta, stagiu;
        String status = "Respins";

        try {
            varsta = Integer.parseInt(tfVarsta.getText());
            stagiu = Integer.parseInt(tfStagiu.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vârsta și stagiul trebuie să fie numere!");
            return;
        }

        ManagerCereri.updateDateCerere(nr, sex, varsta, stagiu);

        if (tipPensieCurent.toLowerCase().contains("varsta")) {
            if ((sex.equalsIgnoreCase("F") && varsta >= 60 && stagiu >= 30) ||
                    (sex.equalsIgnoreCase("M") && varsta >= 65 && stagiu >= 35)) {
                status = "Admis";
            }

        } else if (tipPensieCurent.toLowerCase().contains("invalid")) {
            try {
                if ((varsta < 25 && stagiu >= 5) ||
                        (varsta <= 31 && stagiu >= 8) ||
                        (varsta <= 37 && stagiu >= 11) ||
                        (varsta <= 43 && stagiu >= 14) ||
                        (varsta <= 49 && stagiu >= 18) ||
                        (varsta <= 55 && stagiu >= 22) ||
                        (varsta > 55 && stagiu >= 25)) {
                    status = "Admis";
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Grad invaliditate invalid.");
                return;
            }

        } else if (tipPensieCurent.toLowerCase().contains("urmas")) {
            try {
                int nrUrmasi = Integer.parseInt(tfNrUrmasi.getText());
                if (nrUrmasi >= 1) {
                    status = "Admis";
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Numar urmași invalid!");
                return;
            }
        }

        boolean statusActualizat = ManagerCereri.updateStatus(nr, status);

        if (status.equals("Admis")) {
            String numarDecizie = "D" + System.currentTimeMillis();
            boolean decizieOk = ManagerCereri.updateNumarDecizie(nr, numarDecizie);
            if (!decizieOk) {
                JOptionPane.showMessageDialog(this, "Nu s-a putut salva numarul deciziei!");
            }
        }

        lblStatus.setText("Status: " + status);
        JOptionPane.showMessageDialog(this, "Status actualizat: " + status);
    }
}

import javax.swing.*;
import java.awt.*;

public class PensieVarstaPanel extends JPanel {

    public PensieVarstaPanel() {
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(7, 2, 5, 5));
        JTextField tfNume = new JTextField();
        JTextField tfPrenume = new JTextField();
        JTextField tfAdresa = new JTextField();
        JTextField tfVarsta = new JTextField();
        JTextField tfStagiu = new JTextField();
        JComboBox<String> cbSex = new JComboBox<>(new String[]{"M", "F"});

        JTextArea taOutput = new JTextArea();
        taOutput.setEditable(false);
        taOutput.setRows(7);

        form.add(new JLabel("Nume:"));
        form.add(tfNume);
        form.add(new JLabel("Prenume:"));
        form.add(tfPrenume);
        form.add(new JLabel("Adresa:"));
        form.add(tfAdresa);
        form.add(new JLabel("Varsta:"));
        form.add(tfVarsta);
        form.add(new JLabel("Stagiu cotizare (ani):"));
        form.add(tfStagiu);
        form.add(new JLabel("Sex (M/F):"));
        form.add(cbSex);

        JButton btnSubmit = new JButton("Generează pensie");
        JButton btnBack = new JButton("Înapoi");

        btnSubmit.addActionListener(e -> {
            String nume = tfNume.getText().trim();
            String prenume = tfPrenume.getText().trim();
            String adresa = tfAdresa.getText().trim();
            String varstaText = tfVarsta.getText().trim();
            String stagiuText = tfStagiu.getText().trim();
            String sex = (String) cbSex.getSelectedItem();


            if (nume.isEmpty() || prenume.isEmpty() || adresa.isEmpty() || varstaText.isEmpty() || stagiuText.isEmpty()) {
                taOutput.setText("Toate câmpurile trebuie completate!");
                return;
            }

            if (!nume.matches("[a-zA-ZăâîșțĂÂÎȘȚ ]+") || !prenume.matches("[a-zA-ZăâîșțĂÂÎȘȚ ]+")) {
                taOutput.setText("Numele și prenumele trebuie să conțină doar litere!");
                return;
            }

            int varsta, stagiu;
            try {
                varsta = Integer.parseInt(varstaText);
                stagiu = Integer.parseInt(stagiuText);

                if (varsta < 0 || varsta > 120 || stagiu < 0 || stagiu > 60) {
                    taOutput.setText("Introduceți valori realiste pentru vârstă (0–120) și stagiu (0–60)!");
                    return;
                }

            } catch (NumberFormatException ex) {
                taOutput.setText("Introduceți valori numerice valide pentru vârstă și stagiu!");
                return;
            }

            boolean admis = (sex.equals("F") && varsta >= 60 && stagiu >= 30) ||
                    (sex.equals("M") && varsta >= 65 && stagiu >= 35);

            String status = admis ? "Admis" : "Respins";
            String numarDecizie = "V" + System.currentTimeMillis();

            boolean ok = ManagerCereri.memoreazaCerere(
                    nume, prenume, adresa, "Varsta",
                    varsta, stagiu, sex, numarDecizie, status
            );

            if (ok) {
                taOutput.setText("Număr decizie: " + numarDecizie + "\n" +
                        "Pensionar: " + nume + " " + prenume + "\n" +
                        "Status: " + status);
            } else {
                taOutput.setText("Eroare la salvarea cererii.");
            }
        });

        btnBack.addActionListener(e -> {
            JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
            currentFrame.dispose();
        });

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.add(btnSubmit);
        buttonsPanel.add(btnBack);

        add(form, BorderLayout.NORTH);
        add(buttonsPanel, BorderLayout.CENTER);
        add(new JScrollPane(taOutput), BorderLayout.SOUTH);
    }
}

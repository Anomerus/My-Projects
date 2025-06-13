import javax.swing.*;
import java.awt.*;

public class PensieInvaliditatePanel extends JPanel {
    public PensieInvaliditatePanel() {
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(8, 2, 5, 5));
        JTextField tfNume = new JTextField();
        JTextField tfPrenume = new JTextField();
        JTextField tfAdresa = new JTextField();
        JTextField tfVarsta = new JTextField();
        JTextField tfStagiu = new JTextField();
        JTextField tfGradInvaliditate = new JTextField();
        JComboBox<String> cbSex = new JComboBox<>(new String[]{"M", "F"});
        JTextArea taOutput = new JTextArea();
        taOutput.setEditable(false);
        taOutput.setRows(7);

        form.add(new JLabel("Nume:")); form.add(tfNume);
        form.add(new JLabel("Prenume:")); form.add(tfPrenume);
        form.add(new JLabel("Adresa:")); form.add(tfAdresa);
        form.add(new JLabel("Varsta:")); form.add(tfVarsta);
        form.add(new JLabel("Stagiu cotizare (ani):")); form.add(tfStagiu);
        form.add(new JLabel("Sex (M/F):")); form.add(cbSex);
        form.add(new JLabel("Grad Invaliditate (1-3):")); form.add(tfGradInvaliditate);

        JButton btnSubmit = new JButton("Generează pensie");
        JButton btnBack = new JButton("Înapoi");

        btnSubmit.addActionListener(e -> {
            String nume = tfNume.getText().trim();
            String prenume = tfPrenume.getText().trim();
            String adresa = tfAdresa.getText().trim();
            String varstaText = tfVarsta.getText().trim();
            String stagiuText = tfStagiu.getText().trim();
            String gradText = tfGradInvaliditate.getText().trim();
            String sex = (String) cbSex.getSelectedItem();

            // Validari campuri goale
            if (nume.isEmpty() || prenume.isEmpty() || adresa.isEmpty() ||
                    varstaText.isEmpty() || stagiuText.isEmpty() || gradText.isEmpty()) {
                taOutput.setText("Toate câmpurile trebuie completate!");
                return;
            }

            // Validare nume/prenume
            if (!nume.matches("[a-zA-ZăîâșțĂÎÂȘȚ ]+") || !prenume.matches("[a-zA-ZăîâșțĂÎÂȘȚ ]+")) {
                taOutput.setText("Numele și prenumele trebuie să conțină doar litere!");
                return;
            }

            try {
                int varsta = Integer.parseInt(varstaText);
                int stagiu = Integer.parseInt(stagiuText);
                int grad = Integer.parseInt(gradText);

                if (varsta < 0 || varsta > 100 || stagiu < 0 || stagiu > 60) {
                    taOutput.setText("Introduceți valori realiste pentru vârstă (0–100) și stagiu (0–60)!");
                    return;
                }

                if ((varsta - stagiu) < 15) {
                    taOutput.setText("Diferența între vârstă și anii de cotizare trebuie să fie de cel puțin 15 ani!");
                    return;
                }


                if (grad < 1 || grad > 3) {
                    taOutput.setText("Gradul de invaliditate trebuie să fie între 1 și 3.");
                    return;
                }

                String status = (varsta < 25 && stagiu >= 5) ||
                        (varsta <= 31 && stagiu >= 8) ||
                        (varsta <= 37 && stagiu >= 11) ||
                        (varsta <= 43 && stagiu >= 14) ||
                        (varsta <= 49 && stagiu >= 18) ||
                        (varsta <= 55 && stagiu >= 22) ||
                        (varsta > 55 && stagiu >= 25)
                        ? "Admis" : "Respins";

                String numarDecizie = "I" + System.currentTimeMillis();

                boolean ok = ManagerCereri.memoreazaCerereInvaliditate(
                        nume, prenume, adresa, "Invaliditate",
                        varsta, stagiu, sex, numarDecizie, grad, status
                );

                if (ok) {
                    taOutput.setText("Cerere introdusă cu status: " + status + "\nNumăr decizie: " + numarDecizie);
                } else {
                    taOutput.setText("Eroare la salvarea cererii.");
                }

            } catch (NumberFormatException ex) {
                taOutput.setText("Introduceți valori numerice valide pentru vârstă, stagiu și grad.");
            }
        });

        btnBack.addActionListener(e -> ((JFrame) SwingUtilities.getWindowAncestor(this)).dispose());

        JPanel buttons = new JPanel();
        buttons.add(btnSubmit);
        buttons.add(btnBack);

        add(form, BorderLayout.NORTH);
        add(buttons, BorderLayout.CENTER);
        add(new JScrollPane(taOutput), BorderLayout.SOUTH);
    }
}

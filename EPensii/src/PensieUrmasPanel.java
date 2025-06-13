import javax.swing.*;
import java.awt.*;

public class PensieUrmasPanel extends JPanel {
    public PensieUrmasPanel() {
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(6, 2, 5, 5));
        JTextField tfNume = new JTextField();
        JTextField tfPrenume = new JTextField();
        JTextField tfAdresa = new JTextField();
        JTextField tfNrUrmasi = new JTextField();
        JTextField tfCupon = new JTextField();
        JTextArea taOutput = new JTextArea();
        taOutput.setEditable(false);
        taOutput.setRows(7);

        form.add(new JLabel("Nume:")); form.add(tfNume);
        form.add(new JLabel("Prenume:")); form.add(tfPrenume);
        form.add(new JLabel("Adresa:")); form.add(tfAdresa);
        form.add(new JLabel("Nr Urmași:")); form.add(tfNrUrmasi);
        form.add(new JLabel("Cupon (RON):")); form.add(tfCupon);

        JButton btnSubmit = new JButton("Generează pensie");
        JButton btnBack = new JButton("Înapoi");

        btnSubmit.addActionListener(e -> {
            try {
                String nume = tfNume.getText();
                String prenume = tfPrenume.getText();
                String adresa = tfAdresa.getText();
                int nrUrmasi = Integer.parseInt(tfNrUrmasi.getText());
                double cupon = Double.parseDouble(tfCupon.getText());

                double procent = nrUrmasi == 1 ? 0.5 : (nrUrmasi == 2 ? 0.75 : 1.0);
                double valoarePensie = cupon * procent;

                String numarDecizie = "URM" + System.currentTimeMillis();
                String status = "Admis";

                boolean ok = ManagerCereri.memoreazaCerereUrmas(
                        nume, prenume, adresa, "PensieUrmas", "N/A", numarDecizie, nrUrmasi, cupon, status
                );


                if (ok) {
                    taOutput.setText("Cerere introdusă cu succes.\n" +
                            "Număr decizie: " + numarDecizie + "\n" +
                            "Valoare pensie estimată: " + String.format("%.2f", valoarePensie) + " RON\n" +
                            "Status: " + status);
                } else {
                    taOutput.setText("Eroare la salvarea cererii.");
                }

            } catch (NumberFormatException ex) {
                taOutput.setText("Introduceți numere valide pentru număr urmași și cupon.");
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

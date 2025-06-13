import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class StabilirePensieFrame extends JFrame {

    private JTextField tfNrInregistrare;
    private JTextArea taPensionarInfo, taOutput;
    private JButton btnCauta, btnSalarii;
    private double[][] salariiPeAni;
    private int nrAniCotizare;

    public StabilirePensieFrame() {
        setTitle("Stabilire Pensie - Referent");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout());
        tfNrInregistrare = new JTextField(12);
        btnCauta = new JButton("Caută cerere");
        btnSalarii = new JButton("Introdu salarii");
        btnSalarii.setEnabled(false);

        topPanel.add(new JLabel("Număr înregistrare:"));
        topPanel.add(tfNrInregistrare);
        topPanel.add(btnCauta);
        topPanel.add(btnSalarii);

        taPensionarInfo = new JTextArea(8, 50);
        taPensionarInfo.setEditable(false);
        taOutput = new JTextArea(10, 50);
        taOutput.setEditable(false);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(taPensionarInfo), BorderLayout.CENTER);
        add(new JScrollPane(taOutput), BorderLayout.SOUTH);

        btnCauta.addActionListener(e -> cautaCerere());
        btnSalarii.addActionListener(e -> introduSalarii());
    }

    // Cauta cererea in baza de date dupa numar înregistrare si verifica tipul
    private void cautaCerere() {
        String nr = tfNrInregistrare.getText().trim();
        if (nr.isEmpty()) {
            taOutput.setText("Introduceți un număr de înregistrare.");
            return;
        }

        try {
            Statement stmt = Conectare.getInstanta().getStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM cereripensie WHERE NumarInregistrare = \"" + nr + "\"");

            if (rs.next()) {
                String tip = rs.getString("TipPensie");
                String status = rs.getString("Status");

                if ("PensieUrmas".equalsIgnoreCase(tip)) {
                    taPensionarInfo.setText("");
                    taOutput.setText("Pensiile de urmaș se stabilesc automat și nu necesită introducerea salariilor.");
                    btnSalarii.setEnabled(false);
                    return;
                }

                StringBuffer sb = new StringBuffer();
                sb.append("Nume: ").append(rs.getString("Nume")).append("\n");
                sb.append("Prenume: ").append(rs.getString("Prenume")).append("\n");
                sb.append("Adresa: ").append(rs.getString("Adresa")).append("\n");
                sb.append("Tip pensie: ").append(tip).append("\n");
                sb.append("Varsta: ").append(rs.getInt("Varsta")).append(" ani\n");
                sb.append("Stagiu cotizare: ").append(rs.getInt("Stagiu")).append(" ani\n");
                sb.append("Status: ").append(status).append("\n");

                if ("Invaliditate".equalsIgnoreCase(tip)) {
                    sb.append("Grad invaliditate: ").append(rs.getInt("GradInvaliditate")).append("\n");
                }

                taPensionarInfo.setText(sb.toString());

                if (status.equalsIgnoreCase("Respins")) {
                    taOutput.setText("Dosarul este respins. Nu se pot introduce salarii.");
                    btnSalarii.setEnabled(false);
                    return;
                }

                double valoarePensie = rs.getDouble("ValoarePensie");
                String dataPlata = rs.getString("DataPlata");

                if (valoarePensie > 0 && dataPlata != null && !dataPlata.trim().isEmpty()) {
                    taOutput.setText("Pensia este deja stabilită pe data " + dataPlata + ".\nNu mai pot fi introduse salarii pentru această cerere.");
                    btnSalarii.setEnabled(false);
                } else {
                    btnSalarii.setEnabled(true);
                    taOutput.setText("Cerere încărcată cu succes.");
                }

                nrAniCotizare = rs.getInt("Stagiu");

            } else {
                taOutput.setText("Cerere inexistentă.");
                btnSalarii.setEnabled(false);
            }

        } catch (SQLException ex) {
            taOutput.setText("Eroare SQL: " + ex.getMessage());
        }
    }

    // Deschide dialoguri pentru introducerea salariilor brute pentru fiecare an
    private void introduSalarii() {
        salariiPeAni = new double[nrAniCotizare][12];

        for (int an = 0; an < nrAniCotizare; an++) {
            String salariuStr = JOptionPane.showInputDialog(
                    this,
                    "Introduceți salariul brut (RON) pentru anul " + (an + 1) + ":",
                    "Salariu anual",
                    JOptionPane.PLAIN_MESSAGE
            );

            if (salariuStr == null) return;

            try {
                double salariu = Double.parseDouble(salariuStr);
                for (int i = 0; i < 12; i++) {
                    salariiPeAni[an][i] = salariu;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Introduceți un salariu valid!");
                return;
            }
        }

        calculeazaSiSalveazaPensia();
    }

    // Calculeaza punctajul mediu si valoarea pensiei, apoi salveaza in DB

    private void calculeazaSiSalveazaPensia() {
        double[] punctajeAnuale = new double[nrAniCotizare];
        double salariuMediu = 6800;

        for (int an = 0; an < nrAniCotizare; an++) {
            double total = 0;
            for (int luna = 0; luna < 12; luna++) {
                total += salariiPeAni[an][luna] / salariuMediu;
            }
            punctajeAnuale[an] = total / 12;
        }

        double suma = 0;
        for (double p : punctajeAnuale) suma += p;
        double punctajMediu = suma / nrAniCotizare;
        double valoarePunct = 2032;
        double pensie = punctajMediu * valoarePunct;
        double pensieRotunjita = Double.parseDouble(String.format("%.2f", pensie));

        StringBuffer sb = new StringBuffer();
        sb.append("Punctaj mediu anual: ").append(String.format("%.4f", punctajMediu)).append("\n");
        sb.append("Valoare punct pensie: ").append(valoarePunct).append(" RON\n");
        sb.append("Valoare pensie estimată: ").append(String.format("%.2f", pensieRotunjita)).append(" RON\n");

        String nr = tfNrInregistrare.getText();
        String dataPlata = LocalDate.now().toString();

        boolean ok = ManagerCereri.actualizeazaPensie(nr, pensieRotunjita, dataPlata);
        if (ok) {
            String numarDecizie = "DEC" + System.currentTimeMillis();
            boolean decizieOk = ManagerCereri.seteazaNumarDecizie(nr, numarDecizie);
            sb.append("Pensia a fost salvată cu succes în sistem.\n");
            sb.append("Data punerii în plată: ").append(dataPlata).append("\n");
            if (decizieOk) {
                sb.append("Număr decizie: ").append(numarDecizie).append("\n");
            } else {
                sb.append("Eroare la salvarea numărului decizie.\n");
            }
            btnSalarii.setEnabled(false);
        } else {
            sb.append("Eroare la salvarea pensiei în baza de date.");
        }

        taOutput.setText(sb.toString());
    }
}

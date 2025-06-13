import javax.swing.*;
import java.awt.*;

public class EPensiiApp extends JFrame {

    public EPensiiApp() {
        setTitle("E-Pensii");
        setSize(700, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel(new GridLayout(6, 1, 10, 10));

        JButton btnVarsta = new JButton("Pensie Limita de Varsta");
        JButton btnVizualizare = new JButton("Vizualizare cereri");
        JButton btnInvaliditate = new JButton("Pensie de Invaliditate");
        JButton btnUrmas = new JButton("Pensie de Urmas");
        JButton btnStabilire = new JButton("Stabilire pensie (Referent)");
        JButton btnValidare = new JButton("Validare dosare");

        btnVarsta.addActionListener(e -> openPensieVarstaPanel());
        btnVizualizare.addActionListener(e -> openVizualizareCereri());
        btnInvaliditate.addActionListener(e -> openPensieInvaliditatePanel());
        btnUrmas.addActionListener(e -> openPensieUrmasPanel());
        btnStabilire.addActionListener(e -> openStabilirePensieFrame());
        btnValidare.addActionListener(e -> openValidareDosarPanel());

        mainPanel.add(btnVarsta);
        mainPanel.add(btnInvaliditate);
        mainPanel.add(btnUrmas);
        mainPanel.add(btnStabilire);
        mainPanel.add(btnValidare);
        mainPanel.add(btnVizualizare);

        add(mainPanel, BorderLayout.CENTER);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void openPensieVarstaPanel() {
        JFrame frame = new JFrame("Pensie Limita de Varsta");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(700, 600);
        frame.setLocationRelativeTo(null);
        frame.add(new PensieVarstaPanel());
        frame.setVisible(true);
    }

    private void openVizualizareCereri() {
        new VizualizareCereriFrame().setVisible(true);
    }

    private void openPensieInvaliditatePanel() {
        JFrame frame = new JFrame("Pensie de Invaliditate");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(700, 600);
        frame.setLocationRelativeTo(null);
        frame.add(new PensieInvaliditatePanel());
        frame.setVisible(true);
    }

    private void openPensieUrmasPanel() {
        JFrame frame = new JFrame("Pensie de Urmas");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(700, 600);
        frame.setLocationRelativeTo(null);
        frame.add(new PensieUrmasPanel());
        frame.setVisible(true);
    }

    private void openStabilirePensieFrame() {
        new StabilirePensieFrame().setVisible(true);
    }

    private void openValidareDosarPanel() {
        JFrame frame = new JFrame("Validare Dosare");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(700, 600);
        frame.setLocationRelativeTo(null);
        frame.add(new ValidareDosarPanel());
        frame.setVisible(true);
    }
}

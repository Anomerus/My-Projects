import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EPensiiApp());

        new VerificatorCereri().start();
        new MonitorAplicatie().start();



//        ArrayList<Cerere> cereri = new ArrayList<>();
//
//        Cerere c1 = new Cerere(
//                1, "Popescu", "Ion", "Bucuresti", "LimitaVarsta",
//                65, 35, "M", null, null, null,
//                "LIM001", "Admis", 3200.50, "2025-06-01", "V123456"
//        );
//
//        Cerere c2 = new Cerere(
//                2, "Ionescu", "Maria", "Cluj", "Invaliditate",
//                42, 14, "F", 2, null, null,
//                "INV002", "Admis", 2700.00, "2025-06-01", "I789012"
//        );
//
//        Cerere c3 = new Cerere(
//                3, "Georgescu", "Andrei", "Iasi", "PensieUrmas",
//                0, 0, "M", null, 2, 3000.0,
//                "URM003", "Admis", 2250.00, "2025-06-01", "URM345678"
//        );
//
//        cereri.add(c1);
//        cereri.add(c2);
//        cereri.add(c3);
//
//        for (Cerere cerere : cereri) {
//            StringBuffer sb = new StringBuffer();
//            sb.append("ID: ").append(cerere.getId()).append("\n");
//            sb.append("Nume: ").append(cerere.getNume()).append(" ").append(cerere.getPrenume()).append("\n");
//            sb.append("Tip pensie: ").append(cerere.getTipPensie()).append("\n");
//            sb.append("Status: ").append(cerere.getStatus()).append("\n");
//            sb.append("Valoare pensie: ").append(cerere.getValoarePensie()).append(" RON").append("\n");
//            sb.append("Data punere in plata: ").append(cerere.getDataPlata()).append("\n");
//            sb.append("Numar decizie: ").append(cerere.getNumarDecizie()).append("\n");
//            sb.append("-----------------------------");
//            System.out.println(sb.toString());
//        }

    }
}



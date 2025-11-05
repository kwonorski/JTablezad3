import javax.swing.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            var produkty = Arrays.asList(
                    new Product("Laptop", 4500.00, 10),
                    new Product("Telefon", 1800.50, 25),
                    new Product("Monitor", 950.00, 8)
            );

            var model = new ProductTableModel(produkty);
            JTable table = new JTable(model);

            JFrame frame = new JFrame("Tabela produktów");
            frame.add(new JScrollPane(table));
            frame.setSize(400, 300);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}

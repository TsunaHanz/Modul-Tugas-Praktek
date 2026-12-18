package ModulTugasPraktek;

import javax.swing.SwingUtilities;

public class MainAkhir {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormLaundryAkhir().setVisible(true);
            }
        });
    }
}

package Main;
import javax.swing.SwingUtilities;

import View.ThemLichView;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ThemLichView view = new ThemLichView();
            view.setVisible(true);
        });
    }
}


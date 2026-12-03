package form;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;


public final class Main {
    private Main() { }
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) { }
        SwingUtilities.invokeLater(() -> new FormLogin().setVisible(true));
    }
}

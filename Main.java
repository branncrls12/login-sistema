import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        Login login = new Login();
        String u = JOptionPane.showInputDialog("Usuario:");
        String c = JOptionPane.showInputDialog("Contraseña:");

        if (login.validar(u, c)) {
            JOptionPane.showMessageDialog(null, "Acceso concedido");
        } else {
            JOptionPane.showMessageDialog(null, "Acceso denegado");
        }
    }
}

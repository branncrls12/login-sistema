public class Login {
    private final String usuario = "admin";
    private final String contrasena = "1234";

    public boolean validar(String u, String c) {
        return u.equals(usuario) && c.equals(contrasena);
    }
}



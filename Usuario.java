public class Usuario {

    private int idUsuario;
    private String nombre;
    private String email;

    public Usuario(int idUsuario, String nombre, String email) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.email = email;
    }

    public void registrarse() {
        System.out.println("Usuario registrado: " + nombre);
    }

    public void iniciarSesion() {
        System.out.println("Inicio de sesión exitoso: " + email);
    }

    public MetodoPago seleccionarMetodoPago(MetodoPago metodo) {
        System.out.println("Método de pago seleccionado.");
        return metodo;
    }
}
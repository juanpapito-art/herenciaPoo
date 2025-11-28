public class Persona {
    
    protected String nombre;
    protected String apellidos;
    protected int anyoNacimiento;
    protected String dni;
    
    public Persona() {
    }
    
    public Persona(String nombre, String apellidos, int anyoNacimiento) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.anyoNacimiento = anyoNacimiento;
    }
    
    public int edad() {
        return 2025 - anyoNacimiento;
    }
    
    public void ponDNI(String dni) {
        if(dni != null && dni.length() == 9) {
            this.dni = dni;
        } else {
            System.out.println("DNI incorrecto");
        }
    }
    
    public String obtenNombreCompleto() {
        return nombre + " " + apellidos;
    }
    
    public boolean esMayorDeEdad() {
        return edad() >= 18;
    }
    
    public void imprime() {
        System.out.println("Datos Personales: " + nombre 
            + " " + apellidos + " (" 
            + anyoNacimiento + ")");
        if(dni != null) {
            System.out.println("DNI: " + dni);
        }
    }
}

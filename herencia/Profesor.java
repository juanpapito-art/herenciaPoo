public class Profesor extends Persona {
    
    protected String departamento;
    protected String despacho;
    private int horasSemanales;
    
    public Profesor() {
        horasSemanales = 0;
    }
    
    public Profesor(String nombre, String apellidos, int anyoNacimiento) {
        super(nombre, apellidos, anyoNacimiento);
        horasSemanales = 0;
    }
    
    public void asignarDepartamento(String dept, String desp) {
        if(dept == null || dept.length() == 0) {
            System.out.println("Departamento no válido");
            return;
        }
        this.departamento = dept;
        this.despacho = desp;
        System.out.println("Departamento asignado: " + dept);
    }
    
    public void ponHoras(int h) {
        if(h < 0 || h > 40) {
            System.out.println("Número de horas incorrecto");
        } else {
            horasSemanales = h;
        }
    }
    
    public int getHoras() {
        return horasSemanales;
    }
    
    public boolean tiempoCompleto() {
        return horasSemanales >= 20;
    }
    
    public void verDatos() {
        System.out.println("Profesor: " + obtenNombreCompleto());
        if(departamento != null) {
            System.out.println("Departamento: " + departamento);
            if(despacho != null) {
                System.out.println("Despacho: " + despacho);
            }
        }
        System.out.println("Horas semanales: " + horasSemanales);
    }
    
    @Override
    public void imprime() {
        super.imprime();
        if(departamento != null) {
            System.out.println("Dept: " + departamento + " - Despacho: " + despacho);
        }
        System.out.println("Horas: " + horasSemanales + "h/semana");
    }
}
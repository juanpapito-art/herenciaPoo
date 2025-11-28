public class Prueba {
    public static void main(String[] args) {
        Persona vecina = new Persona("Luisa", "Asenjo Martínez", 1978);
        vecina.ponDNI("12345678A");
        
        Alumno unAlumno = new Alumno("Juan", "Ugarte López", 1985);
        unAlumno.ponDNI("87654321B");
        unAlumno.ponGrupo("66", 'M');
        
        Profesor unProfe = new Profesor("Carlos", "García Ruiz", 1975);
        unProfe.ponDNI("11223344C");
        unProfe.asignarDepartamento("Informática", "A-203");
        unProfe.ponHoras(24);
        
        System.out.println("--- Datos iniciales ---");
        vecina.imprime();
        System.out.println();
        
        unAlumno.imprime();
        System.out.println();
        
        unProfe.imprime();
        System.out.println();
        
        System.out.println("--- Registro de notas ---");
        unAlumno.ponNota(7.5);
        unAlumno.ponNota(8.0);
        unAlumno.ponNota(6.5);
        unAlumno.verNotas();
        System.out.println();
        
        System.out.println("--- Control de asistencia ---");
        unAlumno.añadirFalta();
        unAlumno.añadirFalta();
        System.out.println();
        
        System.out.println("--- Info del profesor ---");
        unProfe.verDatos();
        System.out.println("¿Tiempo completo? " + (unProfe.tiempoCompleto() ? "Sí" : "No"));
        System.out.println();
        
        System.out.println("--- Resumen final alumno ---");
        unAlumno.imprime();
        System.out.println("¿Aprobó? " + (unAlumno.aprobo() ? "Sí" : "No"));
    }
}
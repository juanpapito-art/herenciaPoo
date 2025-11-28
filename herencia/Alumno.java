public class Alumno extends Persona {
    
    protected String grupo;
    protected char horario;
    private double nota1, nota2, nota3;
    private int cuantasNotas;
    private int faltas;
    
    public Alumno() {
        cuantasNotas = 0;
        faltas = 0;
    }
    
    public Alumno(String nombre, String apellidos, int anyoNacimiento) {
        super(nombre, apellidos, anyoNacimiento);
        cuantasNotas = 0;
        faltas = 0;
    }
    
    public void ponGrupo(String grupo, char horario) {
        if (grupo == null || grupo.length() == 0) {
            System.out.println("Grupo no válido");
        } else if (horario != 'M' && horario != 'T') {
            System.out.println("Horario no válido");
        } else {
            this.grupo = grupo;
            this.horario = horario;
        }
    }
    
    public void ponNota(double n) {
        if(n < 0 || n > 10) {
            System.out.println("Nota incorrecta");
            return;
        }
        
        if(cuantasNotas == 0) {
            nota1 = n;
            cuantasNotas++;
        } else if(cuantasNotas == 1) {
            nota2 = n;
            cuantasNotas++;
        } else if(cuantasNotas == 2) {
            nota3 = n;
            cuantasNotas++;
        } else {
            System.out.println("Ya están las 3 notas");
        }
    }
    
    public double media() {
        if(cuantasNotas == 0) return 0;
        
        double suma = nota1;
        if(cuantasNotas >= 2) suma += nota2;
        if(cuantasNotas == 3) suma += nota3;
        
        return suma / cuantasNotas;
    }
    
    public void verNotas() {
        System.out.print("Notas de " + nombre + ": ");
        if(cuantasNotas >= 1) System.out.print(nota1 + " ");
        if(cuantasNotas >= 2) System.out.print(nota2 + " ");
        if(cuantasNotas == 3) System.out.print(nota3);
        System.out.println();
        
        if(cuantasNotas > 0) {
            System.out.println("Media: " + media());
        }
    }
    
    public void añadirFalta() {
        faltas++;
        System.out.println("Falta registrada. Total: " + faltas);
        if(faltas >= 5) {
            System.out.println("AVISO: Demasiadas faltas");
        }
    }
    
    public int getFaltas() {
        return faltas;
    }
    
    public boolean aprobo() {
        return media() >= 5.0 && cuantasNotas > 0;
    }
    
    public String situacion() {
        if(cuantasNotas == 0) {
            return "Sin evaluar";
        }
        double m = media();
        if(m >= 9) return "Sobresaliente";
        if(m >= 7) return "Notable";
        if(m >= 5) return "Aprobado";
        return "Suspenso";
    }
    
    public void imprimeGrupo() {
        System.out.println(" Grupo " + grupo + horario);
    }
    
    @Override
    public void imprime() {
        super.imprime();
        imprimeGrupo();
        System.out.println("Faltas: " + faltas);
        if(cuantasNotas > 0) {
            System.out.println("Situación: " + situacion());
        }
    }
}
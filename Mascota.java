// Clase Mascota - Representa una mascota virtual
public class Mascota {
    // Propiedades privadas (encapsulación)
    private String nombre;
    private String tipo; // perro, gato, etc.
    private int nivelHambre; // 0-100
    private int nivelFelicidad; // 0-100
    private int nivelEnergia; // 0-100
    
    // Constructor - Inicializa la mascota con valores por defecto
    public Mascota(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivelHambre = 50;
        this.nivelFelicidad = 50;
        this.nivelEnergia = 50;
    }
    
    // Métodos getter - Permiten leer las propiedades privadas
    public String getNombre() {
        return nombre;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public int getNivelHambre() {
        return nivelHambre;
    }
    
    public int getNivelFelicidad() {
        return nivelFelicidad;
    }
    
    public int getNivelEnergia() {
        return nivelEnergia;
    }
    
    // Métodos setter - Permiten modificar las propiedades privadas
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    // Método para alimentar a la mascota
    public void alimentar() {
        nivelHambre = Math.max(0, nivelHambre - 30); // Reduce el hambre
        nivelEnergia = Math.min(100, nivelEnergia + 10); // Aumenta energía
        nivelFelicidad = Math.min(100, nivelFelicidad + 5); // Aumenta felicidad
    }
    
    // Método para jugar con la mascota
    public void jugar() {
        nivelFelicidad = Math.min(100, nivelFelicidad + 25); // Aumenta felicidad
        nivelEnergia = Math.max(0, nivelEnergia - 20); // Reduce energía
        nivelHambre = Math.min(100, nivelHambre + 15); // Aumenta hambre
    }
    
    // Método para dormir (recuperar energía)
    public void dormir() {
        nivelEnergia = Math.min(100, nivelEnergia + 40); // Recupera energía
        nivelHambre = Math.min(100, nivelHambre + 10); // Aumenta un poco el hambre
    }
    
    // Método para acariciar a la mascota
    public void acariciar() {
        nivelFelicidad = Math.min(100, nivelFelicidad + 15); // Aumenta felicidad
    }
    
    // Método toString - Convierte el objeto a una representación en texto
    @Override
    public String toString() {
        return "🐾 Mascota: " + nombre + " (" + tipo + ")\n" +
               "━━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
               "🍖 Hambre: " + nivelHambre + "/100\n" +
               "😊 Felicidad: " + nivelFelicidad + "/100\n" +
               "⚡ Energía: " + nivelEnergia + "/100\n" +
               "━━━━━━━━━━━━━━━━━━━━━━━━━━";
    }
    
    // Método para verificar si la mascota está en buen estado
    public boolean estaFeliz() {
        return nivelFelicidad > 70 && nivelHambre < 70 && nivelEnergia > 30;
    }
    
    // Método para obtener el estado de ánimo
    public String getEstadoAnimo() {
        if (nivelFelicidad > 80) {
            return "¡Muy feliz! 😄";
        } else if (nivelFelicidad > 50) {
            return "Contento 🙂";
        } else if (nivelFelicidad > 20) {
            return "Un poco triste 😐";
        } else {
            return "Muy triste 😢";
        }
    }
}

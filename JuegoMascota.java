import javax.swing.JOptionPane; // Importamos JOptionPane para ventanas gráficas

// Clase principal del juego
public class JuegoMascota {
    
    // Método principal - Punto de entrada del programa
    public static void main(String[] args) {
        
        // Mostramos mensaje de bienvenida
        JOptionPane.showMessageDialog(null, 
            "🎮 ¡Bienvenido al Juego de Mascotas Virtuales! 🎮\n\n" +
            "Cuida de tu mascota para mantenerla feliz y saludable.",
            "Bienvenida",
            JOptionPane.INFORMATION_MESSAGE);
        
        // Solicitamos el nombre de la mascota al usuario
        String nombreMascota = JOptionPane.showInputDialog(null,
            "¿Cómo se llamará tu mascota?",
            "Nombre de Mascota",
            JOptionPane.QUESTION_MESSAGE);
        
        // Verificamos que el usuario haya ingresado un nombre
        if (nombreMascota == null || nombreMascota.trim().isEmpty()) {
            nombreMascota = "Firulais"; // Nombre por defecto
        }
        
        // Creamos un array de opciones para el tipo de mascota
        String[] tiposMascota = {"🐶 Perro", "🐱 Gato", "🐹 Hámster", "🐰 Conejo"};
        
        // Mostramos un cuadro de diálogo para elegir el tipo de mascota
        String tipoSeleccionado = (String) JOptionPane.showInputDialog(null,
            "¿Qué tipo de mascota quieres?",
            "Tipo de Mascota",
            JOptionPane.QUESTION_MESSAGE,
            null,
            tiposMascota,
            tiposMascota[0]);
        
        // Si el usuario cancela, asignamos un tipo por defecto
        if (tipoSeleccionado == null) {
            tipoSeleccionado = "🐶 Perro";
        }
        
        // Creamos el objeto Mascota usando el constructor
        Mascota miMascota = new Mascota(nombreMascota, tipoSeleccionado);
        
        // Variable para controlar el bucle del juego
        boolean jugando = true;
        
        // Bucle principal del juego
        while (jugando) {
            
            // Mostramos el estado actual de la mascota usando toString()
            String estadoActual = miMascota.toString() + "\n" +
                                 "Estado de ánimo: " + miMascota.getEstadoAnimo();
            
            // Creamos un array con las opciones del menú
            String[] opciones = {
                "🍖 Alimentar",
                "🎾 Jugar",
                "😴 Dormir",
                "💕 Acariciar",
                "📊 Ver Estado",
                "❌ Salir"
            };
            
            // Mostramos el menú de opciones
            int opcion = JOptionPane.showOptionDialog(null,
                estadoActual + "\n\n¿Qué quieres hacer?",
                "Juego de Mascota - " + miMascota.getNombre(),
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]);
            
            // Procesamos la opción seleccionada
            switch (opcion) {
                case 0: // Alimentar
                    miMascota.alimentar(); // Llamamos al método alimentar()
                    JOptionPane.showMessageDialog(null,
                        "¡" + miMascota.getNombre() + " ha comido! 🍖\n" +
                        "Hambre: " + miMascota.getNivelHambre() + "/100",
                        "Alimentar",
                        JOptionPane.INFORMATION_MESSAGE);
                    break;
                    
                case 1: // Jugar
                    // Verificamos si tiene suficiente energía para jugar
                    if (miMascota.getNivelEnergia() < 15) {
                        JOptionPane.showMessageDialog(null,
                            miMascota.getNombre() + " está muy cansado para jugar.\n" +
                            "¡Déjalo dormir primero! 😴",
                            "Sin energía",
                            JOptionPane.WARNING_MESSAGE);
                    } else {
                        miMascota.jugar(); // Llamamos al método jugar()
                        JOptionPane.showMessageDialog(null,
                            "¡" + miMascota.getNombre() + " se divirtió mucho! 🎾\n" +
                            "Felicidad: " + miMascota.getNivelFelicidad() + "/100",
                            "Jugar",
                            JOptionPane.INFORMATION_MESSAGE);
                    }
                    break;
                    
                case 2: // Dormir
                    miMascota.dormir(); // Llamamos al método dormir()
                    JOptionPane.showMessageDialog(null,
                        "¡" + miMascota.getNombre() + " tomó una siesta! 😴\n" +
                        "Energía: " + miMascota.getNivelEnergia() + "/100",
                        "Dormir",
                        JOptionPane.INFORMATION_MESSAGE);
                    break;
                    
                case 3: // Acariciar
                    miMascota.acariciar(); // Llamamos al método acariciar()
                    JOptionPane.showMessageDialog(null,
                        "¡" + miMascota.getNombre() + " ronronea de felicidad! 💕\n" +
                        "Felicidad: " + miMascota.getNivelFelicidad() + "/100",
                        "Acariciar",
                        JOptionPane.INFORMATION_MESSAGE);
                    break;
                    
                case 4: // Ver Estado
                    // Usamos los getters para obtener información
                    String estadoDetallado = 
                        "📊 ESTADO DETALLADO 📊\n\n" +
                        "Nombre: " + miMascota.getNombre() + "\n" +
                        "Tipo: " + miMascota.getTipo() + "\n\n" +
                        "Hambre: " + miMascota.getNivelHambre() + "/100\n" +
                        "Felicidad: " + miMascota.getNivelFelicidad() + "/100\n" +
                        "Energía: " + miMascota.getNivelEnergia() + "/100\n\n" +
                        "Estado: " + miMascota.getEstadoAnimo() + "\n" +
                        (miMascota.estaFeliz() ? "✅ Tu mascota está muy bien!" : 
                         "⚠️ Tu mascota necesita atención");
                    
                    JOptionPane.showMessageDialog(null,
                        estadoDetallado,
                        "Estado de " + miMascota.getNombre(),
                        JOptionPane.INFORMATION_MESSAGE);
                    break;
                    
                case 5: // Salir
                case -1: // Usuario cerró la ventana
                    // Confirmamos si realmente quiere salir
                    int confirmar = JOptionPane.showConfirmDialog(null,
                        "¿Seguro que quieres salir?\n" +
                        miMascota.getNombre() + " te extrañará... 😢",
                        "Confirmar Salida",
                        JOptionPane.YES_NO_OPTION);
                    
                    if (confirmar == JOptionPane.YES_OPTION) {
                        jugando = false; // Terminamos el bucle
                        JOptionPane.showMessageDialog(null,
                            "¡Gracias por jugar!\n" +
                            "¡" + miMascota.getNombre() + " te estará esperando! 👋",
                            "Hasta pronto",
                            JOptionPane.INFORMATION_MESSAGE);
                    }
                    break;
            }
            
            // Verificamos advertencias basadas en los niveles (usando getters)
            if (miMascota.getNivelHambre() > 80 && jugando) {
                JOptionPane.showMessageDialog(null,
                    "⚠️ ¡" + miMascota.getNombre() + " tiene mucha hambre!\n" +
                    "Deberías alimentarlo pronto.",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            }
            
            if (miMascota.getNivelEnergia() < 20 && jugando) {
                JOptionPane.showMessageDialog(null,
                    "⚠️ ¡" + miMascota.getNombre() + " está muy cansado!\n" +
                    "Necesita dormir.",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}

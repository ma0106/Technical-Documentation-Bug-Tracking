import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Collections;
import java.util.ArrayList;

public class JuegoMemoria extends JFrame {
    // Componentes de la interfaz
    private JPanel laminaTablero;
    private JLabel etiquetaIntentos;
    
    // Lógica del juego
    private int intentos = 0;
    private int parejasEncontradas = 0;
    private JButton primeraCarta = null;
    private JButton segundaCarta = null;
    private Color colorPrimero, colorSegundo;

    public JuegoMemoria() {
        // Configuración del JFrame (Marco)
        setTitle("Juego de Memoria - Java Swing");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Indica que el programa concluye al cerrar
        setLayout(new BorderLayout()); // Usamos BorderLayout para organizar la etiqueta y el tablero [cite: 3]

        // 1. Etiqueta de Intentos (Reto Adicional)
        etiquetaIntentos = new JLabel("Intentos: 0", SwingConstants.CENTER);
        etiquetaIntentos.setFont(new Font("Arial", Font.BOLD, 18));
        add(etiquetaIntentos, BorderLayout.NORTH);

        // 2. Panel del Tablero (Lámina)
        laminaTablero = new JPanel();
        // GridLayout: 4 filas x 4 columnas para 16 cartas (8 colores) [cite: 3]
        laminaTablero.setLayout(new GridLayout(4, 4, 10, 10)); 
        
        prepararCartas(); // Método para crear y mezclar las cartas
        
        add(laminaTablero, BorderLayout.CENTER);

        // IMPORTANTE: setVisible siempre al final
        setVisible(true); 
    }

    private void prepararCartas() {
        // Definimos 8 colores (parejas)
        Color[] colores = {
            Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, 
            Color.MAGENTA, Color.ORANGE, Color.CYAN, Color.PINK
        };

        // Creamos la lista de 16 cartas
        ArrayList<Color> baraja = new ArrayList<>();
        for (Color c : colores) {
            baraja.add(c);
            baraja.add(c);
        }
        
        // Mezclamos aleatoriamente
        Collections.shuffle(baraja);

        // Creamos los 16 JButtons 
        for (int i = 0; i < 16; i++) {
            JButton boton = new JButton("?");
            boton.setBackground(Color.LIGHT_GRAY); // Color original [cite: 8]
            Color colorOculto = baraja.get(i);

            // Gestionamos el evento de clic [cite: 5]
            boton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    gestionarClick(boton, colorOculto);
                }
            });
            laminaTablero.add(boton);
        }
    }

    private void gestionarClick(JButton boton, Color colorOculto) {
        // Evita que el usuario pulse más de dos cartas a la vez o la misma carta
        if (primeraCarta != null && segundaCarta != null) return;
        if (boton == primeraCarta) return;

        // Cambiar color de la carta pulsada [cite: 5]
        boton.setBackground(colorOculto);
        boton.setText("");

        if (primeraCarta == null) {
            primeraCarta = boton;
            colorPrimero = colorOculto;
        } else {
            segundaCarta = boton;
            colorSegundo = colorOculto;
            
            // Incrementamos y actualizamos intentos 
            intentos++;
            etiquetaIntentos.setText("Intentos: " + intentos);
            
            verificarPareja();
        }
    }

    private void verificarPareja() {
        // Usamos un Timer para que el jugador vea la carta antes de que pase algo 
        Timer pausa = new Timer(700, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (colorPrimero.equals(colorSegundo)) {
                    // Si son iguales, desaparecen [cite: 7]
                    primeraCarta.setVisible(false);
                    segundaCarta.setVisible(false);
                    parejasEncontradas++;
                    
                    // Si completa el juego [cite: 12]
                    if (parejasEncontradas == 8) {
                        JOptionPane.showMessageDialog(null, "¡Enhorabuena! Has terminado el juego.");
                    }
                } else {
                    // Si son diferentes, vuelven a su color original [cite: 8]
                    primeraCarta.setBackground(Color.LIGHT_GRAY);
                    primeraCarta.setText("?");
                    segundaCarta.setBackground(Color.LIGHT_GRAY);
                    segundaCarta.setText("?");
                }
                // Limpiamos selección para el siguiente turno
                primeraCarta = null;
                segundaCarta = null;
            }
        });
        pausa.setRepeats(false);
        pausa.start();
    }

    public static void main(String[] args) {
        // Ejecutamos la aplicación
        new JuegoMemoria();
    }
}
package burbujasimulador;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class BurbujaSimulador extends JFrame {

    private static final Color FONDO = new Color(11, 13, 23);
    private static final Color PANEL = new Color(17, 21, 34);
    private static final Color TEXTO = new Color(237, 241, 255);
    private static final Color MORADO = new Color(130, 108, 236);
    private static final Color ROJO = new Color(231, 75, 104);
    private static final Color NARANJA = new Color(242, 138, 73);
    private static final Color VERDE = new Color(55, 201, 130);

    /** Una "foto" del arreglo en un momento de la animacion. */
    private static class Paso {
        final int[] arreglo;
        final String mensaje;
        final int a, b;          // barras resaltadas (-1 = ninguna)
        final boolean cambio;    // true = intercambio, false = comparacion
        final int ordenados;     // cuantos elementos del final ya estan fijos

        Paso(int[] arreglo, String mensaje, int a, int b, boolean cambio, int ordenados) {
            this.arreglo = arreglo.clone();
            this.mensaje = mensaje;
            this.a = a;
            this.b = b;
            this.cambio = cambio;
            this.ordenados = ordenados;
        }
    }

    private final JTextField txtDatos = new JTextField("5, 2, 8, 1, 7, 3, 6, 4", 25);
    private final JButton btnEjecutar = new JButton("Ejecutar Animacion");
    private final JLabel lblEstado = new JLabel("Pulsa \"Ejecutar Animacion\".");
    private final JSlider sldVelocidad = new JSlider(120, 1000, 520);
    private final PanelBarras panelBarras = new PanelBarras();
    private final Timer reloj = new Timer(520, e -> siguientePaso());

    private List<Paso> pasos = new ArrayList<>();
    private int actual = 0;

    public BurbujaSimulador() {
        super("Ordenamiento Burbuja - Simulador visual");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1050, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(FONDO);

        JPanel arriba = new JPanel();
        arriba.setBackground(PANEL);
        arriba.add(etiqueta("Datos:"));
        arriba.add(txtDatos);
        arriba.add(btnEjecutar);
        arriba.add(etiqueta("Pausa (ms):"));
        sldVelocidad.setBackground(PANEL);
        arriba.add(sldVelocidad);

        JTextArea codigo = new JTextArea(
                "void bubbleSort(int[] a) {\n"
                + "  int n = a.length;\n"
                + "  for (int i = 0; i < n - 1; i++) {\n"
                + "    boolean cambio = false;\n"
                + "    for (int j = 0; j < n - i - 1; j++) {\n"
                + "      if (a[j] > a[j + 1]) {\n"
                + "        int aux = a[j];\n"
                + "        a[j] = a[j + 1];\n"
                + "        a[j + 1] = aux;\n"
                + "        cambio = true;\n"
                + "      }\n"
                + "    }\n"
                + "    if (!cambio) break;\n"
                + "  }\n"
                + "}");
        codigo.setEditable(false);
        codigo.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        codigo.setBackground(PANEL);
        codigo.setForeground(TEXTO);
        codigo.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        lblEstado.setForeground(TEXTO);
        lblEstado.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        lblEstado.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

        add(arriba, BorderLayout.NORTH);
        add(codigo, BorderLayout.WEST);
        add(panelBarras, BorderLayout.CENTER);
        add(lblEstado, BorderLayout.SOUTH);

        btnEjecutar.addActionListener(e -> ejecutar());
        sldVelocidad.addChangeListener(e -> reloj.setDelay(sldVelocidad.getValue()));

        panelBarras.mostrar(new Paso(new int[]{5, 2, 8, 1, 7, 3, 6, 4}, "", -1, -1, false, 0));
    }

    private JLabel etiqueta(String texto) {
        JLabel l = new JLabel(texto);
        l.setForeground(TEXTO);
        return l;
    }

    private void ejecutar() {
        String[] partes = txtDatos.getText().split(",", -1);
        int[] datos = new int[partes.length];
        try {
            for (int i = 0; i < partes.length; i++) {
                datos[i] = Integer.parseInt(partes[i].trim());
            }
        } catch (NumberFormatException ex) {
            lblEstado.setText("Ingresa numeros enteros separados por comas.");
            return;
        }
        pasos = generarPasos(datos);
        actual = 0;
        btnEjecutar.setEnabled(false);
        siguientePaso();
        reloj.setInitialDelay(sldVelocidad.getValue());
        reloj.start();
    }

    private void siguientePaso() {
        Paso p = pasos.get(actual);
        panelBarras.mostrar(p);
        lblEstado.setText("Paso " + (actual + 1) + " / " + pasos.size() + ":  " + p.mensaje);
        actual++;
        if (actual == pasos.size()) {
            reloj.stop();
            btnEjecutar.setEnabled(true);
        }
    }

    private static List<Paso> generarPasos(int[] datos) {
        int[] a = datos.clone();
        int n = a.length;
        List<Paso> lista = new ArrayList<>();
        lista.add(new Paso(a, "Estado inicial del arreglo.", -1, -1, false, 0));

        for (int i = 0; i < n - 1; i++) {
            boolean cambio = false;
            for (int j = 0; j < n - i - 1; j++) {
                lista.add(new Paso(a, "Comparando " + a[j] + " y " + a[j + 1] + ".", j, j + 1, false, i));
                if (a[j] > a[j + 1]) {
                    int aux = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = aux;
                    cambio = true;
                    lista.add(new Paso(a, "Intercambio: " + aux + " <-> " + a[j] + ".", j, j + 1, true, i));
                }
            }
            lista.add(new Paso(a, "Pasada " + (i + 1) + " terminada.", -1, -1, false, i + 1));
            if (!cambio) {
                break;
            }
        }
        lista.add(new Paso(a, "Arreglo ordenado!", -1, -1, false, n));
        return lista;
    }

    private static class PanelBarras extends JPanel {
        private Paso paso;

        PanelBarras() {
            setBackground(FONDO);
        }

        void mostrar(Paso p) {
            paso = p;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (paso == null) {
                return;
            }
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int[] a = paso.arreglo;
            double min = a[0], max = a[0];
            for (int v : a) {
                min = Math.min(min, v);
                max = Math.max(max, v);
            }
            int ancho = Math.max(1, (getWidth() - 20) / a.length);
            int base = getHeight() - 30;

            for (int i = 0; i < a.length; i++) {
                double proporcion = max == min ? 0.7 : 0.25 + (a[i] - min) / (max - min) * 0.7;
                int alto = (int) (proporcion * (base - 10));
                int x = 10 + i * ancho;

                Color color = MORADO;
                if (i >= a.length - paso.ordenados) {
                    color = VERDE;
                }
                if (i == paso.a || i == paso.b) {
                    color = paso.cambio ? NARANJA : ROJO;
                }
                g2.setColor(color);
                g2.fillRoundRect(x + 4, base - alto, Math.max(1, ancho - 8), alto, 12, 12);
                g2.setColor(Color.WHITE);
                g2.drawString(String.valueOf(a[i]), x + ancho / 2 - 6, base - alto + 20);
                g2.setColor(Color.GRAY);
                g2.drawString(String.valueOf(i), x + ancho / 2 - 3, base + 18);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BurbujaSimulador().setVisible(true));
    }
}

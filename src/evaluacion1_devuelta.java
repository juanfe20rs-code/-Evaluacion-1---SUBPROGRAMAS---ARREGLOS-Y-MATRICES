import javax.swing.*; // Librería para componentes gráficos (ventanas, botones, etc.)
import javax.swing.table.DefaultTableModel; // Modelo para manejar datos de la tabla

// Clase principal que hereda de JFrame (ventana)
public class evaluacion1_devuelta extends JFrame {

    // Arreglo con las denominaciones disponibles en la caja
    private int[] DENOMINACIONES = {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50};

    // Arreglo que indica si la denominación es billete o moneda
    private String[] TIPO = {"billete", "billete", "billete", "billete","billete", "billete", "moneda", "moneda", "moneda", "moneda"};

    // Arreglo donde se guarda la existencia de cada denominación
    private int[] EXISTENCIAS = new int[DENOMINACIONES.length];

    // Componentes gráficos de la interfaz
    private JComboBox<String> cmbDenominacion; // Combo para elegir denominación
    private JTextField txtExistencia; // Campo para ingresar existencia
    private JTextField txtValor; // Campo para valor a devolver
    private JTable tabla; // Tabla donde se muestra la devolución

    // Método constructor (se ejecuta al crear la ventana)
    public evaluacion1_devuelta() {

        setTitle("Caja registradora"); // Título de la ventana
        setSize(600, 450); // Tamaño de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cerrar programa al cerrar ventana
        setLayout(null); // Usar posicionamiento manual

        // Etiqueta "Denominación"
        JLabel lblDen = new JLabel("Denominación");
        lblDen.setBounds(150, 40, 100, 25); // Posición y tamaño
        add(lblDen); // Agregar a la ventana

        // Crear arreglo de texto para el combo
        String[] opciones = new String[DENOMINACIONES.length];
        for (int i = 0; i < DENOMINACIONES.length; i++) {
            opciones[i] = String.valueOf(DENOMINACIONES[i]); // Convertir a texto
        }

        // Crear combo con las denominaciones
        cmbDenominacion = new JComboBox<>(opciones);
        cmbDenominacion.setBounds(250, 40, 120, 25);
        add(cmbDenominacion);

        // Botón para actualizar existencias
        JButton btnActualizar = new JButton("Actualizar Existencia");
        btnActualizar.setBounds(120, 80, 180, 30);
        add(btnActualizar);

        // Campo para escribir la existencia
        txtExistencia = new JTextField();
        txtExistencia.setBounds(310, 80, 60, 30);
        add(txtExistencia);

        // Etiqueta valor a devolver
        JLabel lblValor = new JLabel("Valor a Devolver");
        lblValor.setBounds(120, 140, 120, 25);
        add(lblValor);

        // Campo donde se escribe el valor a devolver
        txtValor = new JTextField();
        txtValor.setBounds(240, 140, 120, 25);
        add(txtValor);

        // Botón devolver
        JButton btnDevolver = new JButton("Devolver");
        btnDevolver.setBounds(380, 135, 100, 35);
        add(btnDevolver);

        // Crear tabla vacía
        tabla = new JTable();
        JScrollPane scroll = new JScrollPane(tabla); // Permite scroll en la tabla
        scroll.setBounds(80, 190, 440, 150);
        add(scroll);

        // Evento del botón actualizar existencia
        btnActualizar.addActionListener(e -> {
            int indice = cmbDenominacion.getSelectedIndex(); // Posición elegida

            // Si el campo no está vacío
            if (!txtExistencia.getText().isEmpty()) {
                // Guardar la existencia en el arreglo
                EXISTENCIAS[indice] = Integer.parseInt(txtExistencia.getText());
            }
            txtExistencia.setText(""); // Limpiar campo
        });
        // Evento del botón devolver
        btnDevolver.addActionListener(e -> {
            devolver(); // Llamar método que calcula la devolución
        });
    }
    // Método que calcula cómo devolver el dinero
    private void devolver() {

        // Validar que el campo no esté vacío
        if (txtValor.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el valor a devolver");
            return; // Salir del método
        }
        // Convertir el valor ingresado a entero
        int valor = Integer.parseInt(txtValor.getText());

        // Encabezados de la tabla
        String[] encabezados = {"Cantidad", "Presentacion", "Denominacion"};

        // Crear modelo vacío de la tabla
        DefaultTableModel modelo = new DefaultTableModel(encabezados, 0);

        // Recorrer todas las denominaciones (de mayor a menor)
        for (int i = 0; i < DENOMINACIONES.length; i++) {

            // Calcular cuántas unidades se necesitan
            int cantidad = valor / DENOMINACIONES[i];

            // Si se necesitan más de las que hay en existencia
            if (cantidad > EXISTENCIAS[i]) {
                cantidad = EXISTENCIAS[i]; // limitar a lo disponible
            }
            // Si se va a usar al menos una unidad
            if (cantidad > 0) {

                // Agregar fila a la tabla
                modelo.addRow(new Object[]{
                        cantidad,
                        TIPO[i],
                        DENOMINACIONES[i]
                });
                // Restar del valor lo que ya se devolvió
                valor -= cantidad * DENOMINACIONES[i];
            }
        }
        // Mostrar el modelo en la tabla
        tabla.setModel(modelo);

        // Si quedó dinero sin devolver
        if (valor > 0) {
            JOptionPane.showMessageDialog(null, "No hay suficientes existencias para devolver el valor completo");
        }
    }
    // Método principal para ejecutar el programa
    public static void main(String[] args) {
        new evaluacion1_devuelta().setVisible(true); // Mostrar ventana
    }
}
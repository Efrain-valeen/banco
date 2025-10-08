import javax.swing.*;

public class BancoFrame extends javax.swing.JFrame {

    private ColaTurnos cola;
    private int numeroTurno;

    public BancoFrame() {
        initComponents();
        cola = new ColaTurnos();
        numeroTurno = 1;
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtTurnos = new javax.swing.JTextArea();
        jPanel2 = new javax.swing.JPanel();
        btnAgregar = new javax.swing.JButton();
        btnAtender = new javax.swing.JButton();
        btnMostrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema de Turnos Banco XYZ");

        jLabel1.setText("Turnos en espera");

        txtTurnos.setColumns(20);
        txtTurnos.setRows(5);
        txtTurnos.setEditable(false);
        jScrollPane1.setViewportView(txtTurnos);

        jPanel2.setLayout(new java.awt.GridLayout(1, 3, 10, 10));

        btnAgregar.setText("Agregar Turno");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        jPanel2.add(btnAgregar);

        btnAtender.setText("Atender Turno");
        btnAtender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtenderActionPerformed(evt);
            }
        });
        jPanel2.add(btnAtender);

        btnMostrar.setText("Mostrar Turnos");
        btnMostrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarActionPerformed(evt);
            }
        });
        jPanel2.add(btnMostrar);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 480, Short.MAX_VALUE)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {                                           
        String nombre = JOptionPane.showInputDialog(this, "Ingrese el nombre del cliente:");
        if(nombre != null && !nombre.isEmpty()) {
            Turno t = new Turno(numeroTurno++, nombre);
            cola.agregarTurno(t);
            JOptionPane.showMessageDialog(this, "Turno agregado: " + t);
        } else {
            JOptionPane.showMessageDialog(this, "Nombre no válido.");
        }
    }                                          

    private void btnAtenderActionPerformed(java.awt.event.ActionEvent evt) {                                          
        Turno t = cola.atenderTurno();
        if(t != null) {
            JOptionPane.showMessageDialog(this, "Atendiendo: " + t);
        } else {
            JOptionPane.showMessageDialog(this, "No hay turnos por atender.");
        }
    }                                         

    private void btnMostrarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        txtTurnos.setText(cola.mostrarTurnos());
    }                                         

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new BancoFrame().setVisible(true));
    }

    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnAtender;
    private javax.swing.JButton btnMostrar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtTurnos;
}
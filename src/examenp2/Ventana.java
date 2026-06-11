package examenp2;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class Ventana {
    private JTabbedPane tabbedPane1;
    private JTextField txtNombre;
    private JComboBox cmbCategoria;
    private JTextField txtCantidad;
    private JTextField txtPrecio;
    private JButton agregarButton;
    private JList list1;
    private JButton buscarButton;
    private JTextField txtNombreM;
    private JTextField txtPrecioM;
    private JTextField txtCantidadM;
    private JComboBox cmbCategoriaM;
    private JButton modificarButton;
    private JComboBox cmbCategoriaO;
    private JButton ordenarButton;
    private JList list2;
    private JTextField txtNombreB;
    private JButton buscarButton1;
    private JSpinner spinnerI;
    private JSpinner spinnerM;
    private JTextArea textArea1;
    private JPanel Ventana;
    private InventarioProducto productos = new InventarioProducto();

    public Ventana(){
       try{
           productos.cargarDatos();
       }catch(Exception e){
           JOptionPane.showMessageDialog(null,e.getMessage());
       }
       SpinnerNumberModel spm = new SpinnerNumberModel(10,1,1000,1);
       spinnerI.setModel(spm);
       spinnerM.setModel(spm);
        agregarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    int id = Integer.parseInt(spinnerI.getValue().toString());
                    int cantidad = Integer.parseInt(txtCantidad.getText());
                    String nombre = txtNombre.getText();
                    String categoria = cmbCategoria.getSelectedItem().toString();
                    float precio = Float.parseFloat(txtPrecio.getText());
                    productos.adicionarProducto(id, nombre, categoria, cantidad, precio);
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });
        buscarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Producto p = null;
                try {
                    p = productos.buscarID(Integer.parseInt(spinnerI.getValue().toString()));
                    if (p != null) {
                        spinnerM.setEnabled(false);
                        txtNombreM.setText(p.getNombre());
                        txtCantidadM.setText(String.valueOf(p.getCantidad()));
                        cmbCategoriaM.setSelectedItem(p.getCategoria());
                        txtPrecioM.setText(""+p.getPrecio());
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });
        modificarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(spinnerM.getValue().toString());
                int cantidad = Integer.parseInt(txtCantidadM.getText());
                String nombre = txtNombreM.getText();
                String categoria = cmbCategoriaM.getSelectedItem().toString();
                float precio = Float.parseFloat(txtPrecioM.getText());

                productos.editarProducto(id, nombre, categoria, cantidad, precio);
                spinnerM.setEnabled(true);
            }
        });


        ordenarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String categoria = cmbCategoriaO.getSelectedItem().toString();
                List<Producto> lista = productos.buscarCategoria(categoria);
                llenarJList2((ArrayList<Producto>) lista);
            }
        });
        buscarButton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Producto p = productos.buscarNombre(txtNombreB.getText());
                    textArea1.setText(p.toString());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });


    }
    public void llenarJList1(){
        DefaultListModel dlm = new DefaultListModel();
        List<Producto> lista = productos.getInventario();
        for(Producto p : lista){
            dlm.addElement(p);
        }
        list1.setModel(dlm);
    }
    public void llenarJList2(ArrayList<Producto> lista){
        DefaultListModel dlm = new DefaultListModel();
        for(Producto p : lista){
            dlm.addElement(p);
        }
        list2.setModel(dlm);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().Ventana);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}

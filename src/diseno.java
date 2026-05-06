import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class diseno {
    public JTabbedPane tabbedPane1;
    public JPanel panel1;
    public JPanel registrar_cita_medica;
    public JPanel lista_de_pacientes;
    public JPanel costo_atencion;
    public JPanel resumen_operacion;
    public JTextField nombre;
    public JTextField edad;
    public JRadioButton masculinoRadioButton;
    public JRadioButton femeninoRadioButton;
    public JTextField detalle;
    public JButton guardarButton;
    public JTable lista_paciente;
    public JLabel costo;

    public Container getpanel(){
    return panel1;
    }

public JPanel getRootPanel(){
        return panel1;
}

    controlador_cita_medica objeto_controlador;
    controlador_costo objeto_controlador_costo;
    public diseno(){
        objeto_controlador_costo=new controlador_costo(this);
        objeto_controlador=new controlador_cita_medica(this);
        crear_tabla();
    }

    public void crear_tabla(){
        lista_paciente.setModel(new DefaultTableModel(null,new String[]{"Nombre","Edad","Genero","Detalle"}));
    }
}

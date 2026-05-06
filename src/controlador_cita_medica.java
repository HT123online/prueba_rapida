import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class controlador_cita_medica {
    diseno capa_diseno;

public controlador_cita_medica(diseno capa_diseno){
    this.capa_diseno=capa_diseno;
    rellenar_campo();
}
private void rellenar_campo(){

    capa_diseno.guardarButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String nombre=capa_diseno.nombre.getText();
            String edad=capa_diseno.edad.getText();
            String genero="";
            String detalle=capa_diseno.detalle.getText();
            crear_tabla(nombre,edad,genero,detalle);
        }
    });


}
private void crear_tabla(String nombre,String edad,String genero,String detalle){
    String data[] = {nombre,edad,genero,detalle};                                                                  //(alarmaCheckBox.isSelected()) ? "true":"false"
    DefaultTableModel tb=(DefaultTableModel)capa_diseno.lista_paciente.getModel();
    tb.addRow(data);
}

}

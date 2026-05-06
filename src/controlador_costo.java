import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Objects;
import java.util.zip.Adler32;

public class controlador_costo {
    diseno capa_diseno;

    public controlador_costo(diseno capa_diseno){
        this.capa_diseno=capa_diseno;
        costo();
    }
private void costo() {
    capa_diseno.guardarButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("a");
            if (Objects.equals(capa_diseno.detalle.getText(),"dolor de barriga")){
                capa_diseno.costo.setText("10 soles");}

            if (Objects.equals(capa_diseno.detalle.getText(),"problema cardiaco")) {
                capa_diseno.costo.setText("40 soles");
            }

        }
    });


}}
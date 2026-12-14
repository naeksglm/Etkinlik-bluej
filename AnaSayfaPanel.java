import javax.swing.*;
import java.awt.*;

public class AnaSayfaPanel extends JPanel {

    private AnaFrame v_anaFrame;
    private JLabel l_toplamEtkinlikAdedi;

    protected AnaSayfaPanel(AnaFrame p_anaFrame){
        v_anaFrame =p_anaFrame;
        setVisible(true);
        setLayout(new GridLayout(4,1));

        //Baslik
        JLabel l_baslik= new JLabel("Etkinlik Yönetim Sistemi",SwingConstants.CENTER);
        l_baslik.setFont(new Font("Arial", Font.BOLD, 36));
        l_baslik.setBackground(Color.BLUE);
        l_baslik.setOpaque(true);
        l_baslik.setForeground(Color.WHITE);
        add(l_baslik);

        //Hosgeldiniz
        JLabel l_Hosgeldiniz = new JLabel("Hoşgeldiniz Sayın "+p_anaFrame.v_adiSoyadi,SwingConstants.CENTER);
        l_Hosgeldiniz.setFont(new Font("Tahoma", Font.BOLD, 24));
        add(l_Hosgeldiniz);


    }


}

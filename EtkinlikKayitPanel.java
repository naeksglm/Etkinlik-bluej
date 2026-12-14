import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Timestamp;

public class EtkinlikKayitPanel extends JPanel {
    private AnaFrame v_anaFrame;

    private JTextField t_etkinlikAdi;
    private JTextField t_etkinlikYeri;
    private JTextField t_etkinlikZamani;
    private JTextField t_etkinlikSuresiDakika;



    public EtkinlikKayitPanel(AnaFrame p_anaFrame) {
        v_anaFrame = p_anaFrame;
        setVisible(true);
        setLayout(new GridLayout(15,4,10,10));
        ekraniHazirla();
        reset();
    }

    public void ekraniHazirla(){
        Font font = new Font("Arial", Font.BOLD, 14);

        JLabel l_EtkinlikAdi = new JLabel("Etkinlik Adı : ",SwingConstants.RIGHT);
        JLabel l_EtkinlikYeri = new JLabel("Etkinlik Yeri : ",SwingConstants.RIGHT);
        JLabel l_EtkinlikZamani = new JLabel("Etkinlik Zamani (yyyy-aa-gg ss:dd): ",SwingConstants.RIGHT);
        JLabel l_EtkinlikSuresiDakika = new JLabel("Etkinlik Süresi(dk) : ",SwingConstants.RIGHT);
        t_etkinlikAdi = new JTextField(30);
        t_etkinlikYeri = new JTextField(30);
        t_etkinlikZamani = new JTextField(30);
        t_etkinlikSuresiDakika = new JTextField(30);

        l_EtkinlikAdi.setFont(font);
        l_EtkinlikYeri.setFont(font);
        l_EtkinlikZamani.setFont(font);
        l_EtkinlikSuresiDakika.setFont(font);
        t_etkinlikAdi.setFont(font);
        t_etkinlikYeri.setFont(font);
        t_etkinlikZamani.setFont(font);
        t_etkinlikSuresiDakika.setFont(font);

        //Button
        JButton b_Kaydet = new JButton("Kaydet");
        b_Kaydet.addActionListener(new KaydetButtonOlayDinleyicisi());

        bosHucreEkle(20);
        bosHucreEkle(1);add(l_EtkinlikAdi); add(t_etkinlikAdi);bosHucreEkle(1);
        bosHucreEkle(1);add(l_EtkinlikYeri); add(t_etkinlikYeri);bosHucreEkle(1);
        bosHucreEkle(1);add(l_EtkinlikZamani); add(t_etkinlikZamani);bosHucreEkle(1);
        bosHucreEkle(1);add(l_EtkinlikSuresiDakika); add(t_etkinlikSuresiDakika);bosHucreEkle(1);
        bosHucreEkle(1);add(new JLabel()); add(b_Kaydet);bosHucreEkle(1);
        bosHucreEkle(20);
    }

    private void bosHucreEkle(int p_adet){
        v_anaFrame.bosHucreEkle(this,p_adet);
    }

    private class KaydetButtonOlayDinleyicisi implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            try {
                v_anaFrame.v_guiEtkinlik.v_etkinlikController.etkinlikKaydet(
                        t_etkinlikAdi.getText(),
                        t_etkinlikYeri.getText(),
                        t_etkinlikZamani.getText(),
                        t_etkinlikSuresiDakika.getText()
                        );
                v_anaFrame.v_guiEtkinlik.bilgiMesajiniGoster("Kayıt İşlemi Başarılı", false);
                reset();
            } catch (Exception ex) {
                v_anaFrame.v_guiEtkinlik.hataMesajiniGoster("Kayıt işlemi başarısız",false);
            }
        }
    }

    protected void reset() {
        t_etkinlikAdi.setText("");
        t_etkinlikYeri.setText("");
        t_etkinlikZamani.setText(new Timestamp(System.currentTimeMillis()).toString().substring(0,16));
        t_etkinlikSuresiDakika.setText("");
    }

}

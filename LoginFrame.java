import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {

    private GUIEtkinlik v_guiEtkinlik;

    private final JTextField t_kullaniciId = new JTextField(20);
    private final JPasswordField t_sifre = new JPasswordField(20);

    protected LoginFrame(GUIEtkinlik p_guiEtkinlik) throws HeadlessException {
        super("BaÅŸkent Ãœniversitesi Etkinlik Takip Sistemi");
        v_guiEtkinlik =p_guiEtkinlik;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 580));
        setSize(1120, 680);
        setLayout(new BorderLayout());

        kenarBosluklariniAyarla();

        girisBasliginiHazirla();

        kullaniciGirisiniHazirla();
    }

    private void kenarBosluklariniAyarla(){
        JPanel south = new JPanel();
        JPanel west = new JPanel();
        JPanel east = new JPanel();

        south.setPreferredSize(new Dimension(0, 400));
        west.setPreferredSize(new Dimension(400, 0));
        east.setPreferredSize(new Dimension(400, 0));

        add(south, BorderLayout.SOUTH);
        add(west, BorderLayout.WEST);
        add(east, BorderLayout.EAST);
    }
    private void girisBasliginiHazirla(){
        JLabel title = new JLabel("BAÞKENT ÜNÝVERSÝTESÝ ETKÝNLÝK TAKÝP SÝSTEMÝ", SwingConstants.CENTER);
        title.setPreferredSize(new Dimension(0,150));
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title,BorderLayout.NORTH);
    }

    private void kullaniciGirisiniHazirla(){
        JPanel p_kullaniciGiris = new JPanel(new GridLayout(3,2, 10, 10));
        p_kullaniciGiris.setPreferredSize(new Dimension(500,300));
        JLabel l_kullaniciId = new JLabel("Kullanici ID : ",SwingConstants.RIGHT);
        JLabel l_sifre = new JLabel("Å?ifre : ",SwingConstants.RIGHT);

        JButton b_giris = new JButton("Giriþ");
        b_giris.addActionListener(new GirisButtonOlayDinleyicisi());

        p_kullaniciGiris.add(l_kullaniciId);
        p_kullaniciGiris.add(t_kullaniciId);
        p_kullaniciGiris.add(l_sifre);
        p_kullaniciGiris.add(t_sifre);
        p_kullaniciGiris.add(new JLabel());
        p_kullaniciGiris.add(b_giris);

        add(p_kullaniciGiris,BorderLayout.CENTER);
    }

    private class GirisButtonOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            boolean kimlikDogrulamaBasarili=false;
            try {
                kimlikDogrulamaBasarili= v_guiEtkinlik.v_kullaniciController.kimlikDogrula( t_kullaniciId.getText().trim(), new String(t_sifre.getPassword()));
            } catch (Exception ex) {

            }
            /*kimlikDogrulamaBasarili=true;
            t_kullaniciId.setText("admin");*/
            if(kimlikDogrulamaBasarili){
                String kullaniciAdi=t_kullaniciId.getText().trim();
                String adiSoyadi= v_guiEtkinlik.v_kullaniciController.adiSoyadi(kullaniciAdi);
                int rol= v_guiEtkinlik.v_kullaniciController.rolu(kullaniciAdi);
                v_guiEtkinlik.kimlikDogrulamaBasarili(kullaniciAdi,adiSoyadi,rol);
            }else{
                v_guiEtkinlik.hataMesajiniGoster("KullanÄ±cÄ± adÄ± veya ÅŸifre yanlÄ±ÅŸ!",true);
            }
        }
    }

    protected void reset(){
        t_kullaniciId.setText("");
        t_sifre.setText("");
    }
}

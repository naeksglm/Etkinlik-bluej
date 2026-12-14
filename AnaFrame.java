import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AnaFrame extends JFrame {

    //GUI
    protected GUIEtkinlik v_guiEtkinlik;

    // ANA FRAME EKRANLARI
    protected AnaSayfaPanel v_anaSayfaPanel =null;
    protected EtkinlikKayitPanel v_etkinlikKayitPanel =null;
    protected EtkinlikListePanel v_etkinlikListePanel =null;


    private JPanel v_aktifMenuEkrani =null;

    protected String v_adiSoyadi;
    protected String v_kullaniciAdi;
    protected int v_rol =-1;


    protected AnaFrame(GUIEtkinlik p_guiEtkinlik,String p_kullaniciAdi, String p_adiSoyadi, int p_rol) {
        v_guiEtkinlik = p_guiEtkinlik;
        v_kullaniciAdi = p_kullaniciAdi;
        v_adiSoyadi = p_adiSoyadi;
        v_rol = p_rol;
        setTitle("Başkent Üniversitesi Etkinlik Takip Sistemi ( "+p_adiSoyadi+" - "+rolAdi()+" )");


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 580));
        setSize(1120, 680);


    }

    protected void start(){
        menuBarHazirla();
        ekranlariHazirla();
        menuAc(v_anaSayfaPanel);
    }

    private void ekranlariHazirla(){
        v_anaSayfaPanel = new AnaSayfaPanel(this);
        v_etkinlikKayitPanel = new EtkinlikKayitPanel(this);
        v_etkinlikListePanel = new EtkinlikListePanel(this);
    }


    protected void bosHucreEkle(JPanel p_panel,int p_adet){
        for (int i = 0; i < p_adet; i++) {
            p_panel.add(new JLabel());
        }
    }

    private void menuBarHazirla(){
        JMenuBar menuBar = new JMenuBar();


        JMenu m_Dosya = new JMenu("Dosya");
        menuBar.add(m_Dosya);
        JMenuItem mi_Anasayfa = new JMenuItem("Anasayfa");
        m_Dosya.add(mi_Anasayfa);
        mi_Anasayfa.addActionListener(new AnasayfaMenuOlayDinleyicisi());

        if(v_rol == GUIEtkinlik.ROL_YONETICI) {
            JMenu m_YoneticiIslemleri = new JMenu("Yönetici İşlemleri");

            JMenuItem mi_EtkinlikKayit = new JMenuItem("Yeni Etkinlik Tanımlama");
            JMenuItem mi_EtkinlikGuncellemeSilme = new JMenuItem("Etkinlik Güncelleme / Silme");
            JMenuItem mi_KatilimciListesi = new JMenuItem("Katılımcı Listesi");

            mi_EtkinlikKayit.addActionListener(new EtkinlikKayitMenuOlayDinleyicisi());
            mi_EtkinlikGuncellemeSilme.addActionListener(new EtkinlikGuncellemeSilmeMenuOlayDinleyicisi());
            mi_KatilimciListesi.addActionListener(new KatilimciListesiMenuOlayDinleyicisi());

            m_YoneticiIslemleri.add(mi_EtkinlikKayit);
            m_YoneticiIslemleri.add(mi_EtkinlikGuncellemeSilme);
            m_YoneticiIslemleri.add(mi_KatilimciListesi);

            menuBar.add(m_YoneticiIslemleri);
        }

        JMenu m_KullaniciIslemleri = new JMenu("Kullanıcı İşlemleri");
        JMenuItem mi_KayitliOldugumEtkinlikler = new JMenuItem("Kayıtlı Olduğum Etkinlikler");
        JMenuItem mi_EtkinligeKayitOlma = new JMenuItem("Etkinliğe Kayıt Ol");

        mi_KayitliOldugumEtkinlikler.addActionListener(new KayitliOldugumEtkinliklerMenuOlayDinleyicisi());
        mi_EtkinligeKayitOlma.addActionListener(new EtkinligeKayitOlmaMenuOlayDinleyicisi());
        m_KullaniciIslemleri.add(mi_KayitliOldugumEtkinlikler);
        m_KullaniciIslemleri.add(mi_EtkinligeKayitOlma);
        menuBar.add(m_KullaniciIslemleri);

        JMenuItem mi_OturumuKapat = new JMenuItem("Oturumu Kapat");
        m_Dosya.add(mi_OturumuKapat);
        mi_OturumuKapat.addActionListener(new OturumuKapatMenuOlayDinleyicisi());

        setJMenuBar(menuBar);
    }

    protected void menuAc(JPanel p_acilacakEkran){
        if(v_aktifMenuEkrani !=null) {
            if(v_aktifMenuEkrani.equals(p_acilacakEkran)) return;
            remove(v_aktifMenuEkrani);
        }
        add(p_acilacakEkran);
        v_aktifMenuEkrani =p_acilacakEkran;
        revalidate();
        repaint();
    }

    private class OturumuKapatMenuOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            v_adiSoyadi =null;
            v_rol =-1;
            v_kullaniciAdi =null;
            v_guiEtkinlik.logout();
        }
    }

    private class AnasayfaMenuOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            menuAc(v_anaSayfaPanel);
        }
    }

    private class EtkinlikKayitMenuOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            v_etkinlikKayitPanel.reset();
            menuAc(v_etkinlikKayitPanel);
        }
    }

    private class EtkinlikGuncellemeSilmeMenuOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            v_etkinlikListePanel.setEditable(v_rol ==GUIEtkinlik.ROL_YONETICI);
            v_etkinlikListePanel.setKendiEtkinliklerim(false);
            v_etkinlikListePanel.setEtkinligeKayit(false);
            v_etkinlikListePanel.setKatilimciListesiBasma(false);
            v_etkinlikListePanel.tarihleriResetle();
            v_etkinlikListePanel.tabloVerileriniGuncelle();
            v_etkinlikListePanel.setTitle("ETKİNLİK GÜNCELLEME / SİLME");
            menuAc(v_etkinlikListePanel);
        }
    }

    private class KayitliOldugumEtkinliklerMenuOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            v_etkinlikListePanel.setEditable(false);
            v_etkinlikListePanel.setKendiEtkinliklerim(true);
            v_etkinlikListePanel.setEtkinligeKayit(false);
            v_etkinlikListePanel.setKatilimciListesiBasma(false);
            v_etkinlikListePanel.tarihleriResetle();
            v_etkinlikListePanel.tabloVerileriniGuncelle();
            v_etkinlikListePanel.setTitle("KAYITLI OLDU�UM ETK�NL�KLER");
            menuAc(v_etkinlikListePanel);
        }
    }

    private class EtkinligeKayitOlmaMenuOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            v_etkinlikListePanel.setEditable(false);
            v_etkinlikListePanel.setKendiEtkinliklerim(false);
            v_etkinlikListePanel.setEtkinligeKayit(true);
            v_etkinlikListePanel.setKatilimciListesiBasma(false);
            v_etkinlikListePanel.tarihleriResetle();
            v_etkinlikListePanel.tabloVerileriniGuncelle();
            v_etkinlikListePanel.setTitle("ETKİNLİ�?E KAYIT OLMA");
            menuAc(v_etkinlikListePanel);
        }
    }

    private class KatilimciListesiMenuOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            v_etkinlikListePanel.setEditable(false);
            v_etkinlikListePanel.setKendiEtkinliklerim(false);
            v_etkinlikListePanel.setEtkinligeKayit(false);
            v_etkinlikListePanel.setKatilimciListesiBasma(true);
            v_etkinlikListePanel.tarihleriResetle();
            v_etkinlikListePanel.tabloVerileriniGuncelle();
            v_etkinlikListePanel.setTitle("KATILIMCI LİSTESİ ALMA");
            menuAc(v_etkinlikListePanel);
        }
    }

    protected String rolAdi(){
        if(v_rol == v_guiEtkinlik.ROL_YONETICI) return v_guiEtkinlik.ROL_ADI_YONETICI;
        else if(v_rol == v_guiEtkinlik.ROL_OGRENCI) return v_guiEtkinlik.ROL_ADI_OGRENCI;
        else if(v_rol == v_guiEtkinlik.ROL_PERSONEL) return v_guiEtkinlik.ROL_ADI_PERSONEL;
        return null;
    }
}

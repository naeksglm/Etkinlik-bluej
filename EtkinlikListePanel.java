import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Timestamp;

public class EtkinlikListePanel extends JPanel {

    private AnaFrame v_anaFrame;

    private JTable v_table;
    private JScrollPane v_scroll;
    private DefaultTableModel v_model;
    private JButton btn_EtkinligeKayitOl;
    private JButton btn_EtkinliktenCik;
    private JButton btn_Kaydet;
    private JButton btn_Sil;
    private JButton btn_KatilimciListesi;
    private JTextField t_baslangic = new JTextField(15);
    private JTextField t_bitis = new JTextField(15);
    private JLabel l_title;

    private boolean isEditable=false;
    private boolean isKendiEtkinliklerim=false;
    private boolean isEtkinligeKayit=false;
    private boolean isKatilimciListesiBasma=false;


    public EtkinlikListePanel(AnaFrame p_anaFrame) {
        v_anaFrame = p_anaFrame;
        setVisible(true);
        setLayout(new BorderLayout(10,10));
        ekraniHazirla();
    }

    private void ekraniHazirla(){
        kenarBosluklariniAyarla();
        tariheGoreSorgulamaButonunuOlustur();
        tarihleriResetle();
        tabloOlustur();
        butonlariOlustur();
    }

    private void kenarBosluklariniAyarla(){
        JPanel south = new JPanel();
        JPanel north = new JPanel();
        JPanel west = new JPanel();
        JPanel east = new JPanel();

        north.setPreferredSize(new Dimension(0, 200));
        south.setPreferredSize(new Dimension(0, 100));
        west.setPreferredSize(new Dimension(1, 0));
        east.setPreferredSize(new Dimension(1, 0));

        add(north, BorderLayout.NORTH);
        add(south, BorderLayout.SOUTH);
        add(west, BorderLayout.WEST);
        add(east, BorderLayout.EAST);
    }

    private void tabloOlustur(){
        String[] v_sutunlar = {"ID", "Etklinlik Adý", "Yer", "Zaman", "Süre(dk)"};
        v_model = new DefaultTableModel(v_sutunlar, 0){
            public boolean isCellEditable(int p_row, int p_column)
            {
                return isEditable && (p_column != 0);
            }
        };
        v_table = new JTable(v_model);
        v_scroll = new JScrollPane(v_table);
        add(v_scroll,BorderLayout.CENTER);
    }

    private void butonlariOlustur(){
        JPanel altPanel = new JPanel();

        btn_EtkinligeKayitOl =new JButton("Seçilen Etkinliðe Kayýt Ol");
        btn_EtkinligeKayitOl.addActionListener(new EtkintigeKayitOlmaOlayDinleyicisi());
        btn_EtkinliktenCik =new JButton("Seçilen Etkinlikten Çýk");
        btn_EtkinliktenCik.addActionListener(new EtkinliktenCikOlayDinleyicisi());
        btn_Kaydet=new JButton("Seçilen Etkinliði Güncelle");
        btn_Kaydet.addActionListener(new EtkinlikGuncelleOlayDinleyicisi());
        btn_Sil=new JButton("Seçilen Etkinliði Sil");
        btn_Sil.addActionListener(new EtkinlikSilOlayDinleyicisi());
        btn_KatilimciListesi=new JButton("Seçilen Etkinliðin Katýlýmcý Listesini Bas");
        btn_KatilimciListesi.addActionListener(new KatilimciListesiOlayDinleyicisi());

        altPanel.add(btn_Sil);
        altPanel.add(btn_EtkinliktenCik);
        altPanel.add(btn_EtkinligeKayitOl);
        altPanel.add(btn_Kaydet);
        altPanel.add(btn_KatilimciListesi);

        add(altPanel,BorderLayout.SOUTH);
    }

    private void tariheGoreSorgulamaButonunuOlustur(){
        JPanel ustMainPanel = new JPanel();
        ustMainPanel.setLayout(new GridLayout(2,1));

        l_title = new JLabel("Baþlýk",SwingConstants.CENTER);
        l_title.setFont( new Font("Arial", Font.BOLD, 20) );
        l_title.setForeground(Color.BLUE);
        ustMainPanel.add(l_title);

        JPanel ustPanel = new JPanel();
        JLabel l_baslangic=new JLabel("Baþlangýç(yyyy-aa-gg ss:dd):");
        JLabel l_bitis=new JLabel("Bitiþ(yyyy-aa-gg ss:dd):");
        t_baslangic = new JTextField(16);
        t_bitis = new JTextField(16);
        JButton btn_sorgula= new JButton("Sorgula");
        btn_sorgula.addActionListener(new SorgulamaOlayDinleyicisi());
        ustPanel.add(l_baslangic);
        ustPanel.add(t_baslangic);
        ustPanel.add(l_bitis);
        ustPanel.add(t_bitis);
        ustPanel.add(btn_sorgula);
        ustMainPanel.add(ustPanel);

        add(ustMainPanel,BorderLayout.NORTH);
    }

    protected void tarihleriResetle(){
        String baslangic = new Timestamp(System.currentTimeMillis()).toString().substring(0,10)+" 00:00";
        String bitis = new Timestamp(System.currentTimeMillis()+1000L*60*60*24*30*3).toString().substring(0,10)+" 00:00";
        t_baslangic.setText(baslangic);
        t_bitis.setText(bitis);
    }

    protected void setTitle(String p_title){
        l_title.setText(p_title);
    }

    protected void tabloVerileriniGuncelle(){
        String[][] veriler = null;

        if(isKendiEtkinliklerim)
            veriler = v_anaFrame.v_guiEtkinlik.v_etkinlikController.kayitliOldugumEtkinlikler(t_baslangic.getText(),t_bitis.getText(),v_anaFrame.v_kullaniciAdi);
        else if(isEtkinligeKayit)
            veriler = v_anaFrame.v_guiEtkinlik.v_etkinlikController.kayitliOlmadigimEtkinlikler(t_baslangic.getText(),t_bitis.getText(),v_anaFrame.v_kullaniciAdi);
        else
            veriler = v_anaFrame.v_guiEtkinlik.v_etkinlikController.etkinlikListele(t_baslangic.getText(),t_bitis.getText());

        v_model.setRowCount(0);

        for(Object[] v_satir : veriler)
        {
            v_model.addRow(v_satir);
        }
    }

    public boolean isEditable() {
        return isEditable;
    }

    public void setEditable(boolean p_editable) {
        isEditable = p_editable;
        btn_Kaydet.setVisible(p_editable);
        btn_Sil.setVisible(p_editable);
        revalidate();
        repaint();
    }

    public boolean isKendiEtkinliklerim() {
        return isKendiEtkinliklerim;
    }

    public void setKendiEtkinliklerim(boolean p_kendiEtkinliklerim) {
        isKendiEtkinliklerim = p_kendiEtkinliklerim;
        btn_EtkinliktenCik.setVisible(p_kendiEtkinliklerim);
    }

    public boolean isEtkinligeKayit() {
        return isEtkinligeKayit;
    }

    public void setEtkinligeKayit(boolean p_etkinligeKayit) {
        isEtkinligeKayit = p_etkinligeKayit;
        btn_EtkinligeKayitOl.setVisible(p_etkinligeKayit);
        revalidate();
        repaint();
    }

    public boolean isKatilimciListesiBasma() {
        return isKatilimciListesiBasma;
    }

    public void setKatilimciListesiBasma(boolean p_katilimciListesiBasma) {
        isKatilimciListesiBasma = p_katilimciListesiBasma;
        btn_KatilimciListesi.setVisible(p_katilimciListesiBasma);
        revalidate();
        repaint();
    }

    private class SorgulamaOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            tabloVerileriniGuncelle();
        }
    }


    private class EtkintigeKayitOlmaOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            int v_row = v_table.getSelectedRow();

            if (v_row == -1) {
                v_anaFrame.v_guiEtkinlik.hataMesajiniGoster("Lütfen Kayýt Olmak istediðiniz etkinliði seçiniz",false);
                return;
            }

            String etkinlikId = v_table.getValueAt(v_row, 0).toString();

            try {
                v_anaFrame.v_guiEtkinlik.v_etkinlikController.etkinligeKayitOl(etkinlikId,v_anaFrame.v_kullaniciAdi);
                tabloVerileriniGuncelle();
                v_anaFrame.v_guiEtkinlik.bilgiMesajiniGoster("Etkinliðe Kayýt iþlemi BAÞARILI",false);
            } catch (Exception ex) {
                v_anaFrame.v_guiEtkinlik.hataMesajiniGoster("Hata : "+ex,false);
            }

        }
    }
    private class EtkinliktenCikOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            int v_row = v_table.getSelectedRow();

            if (v_row == -1){
                v_anaFrame.v_guiEtkinlik.hataMesajiniGoster("Lütfen Çýkmak istediðiniz etkinliði seçiniz",false);
                return;
            }

            String etkinlikId = v_table.getValueAt(v_row, 0).toString();

            try {
                v_anaFrame.v_guiEtkinlik.v_etkinlikController.etkinliktenCik(etkinlikId,v_anaFrame.v_kullaniciAdi);
                tabloVerileriniGuncelle();
                v_anaFrame.v_guiEtkinlik.bilgiMesajiniGoster("Etkinlikten çýkýþ iþlemi BAÞARILI",false);
            } catch (Exception ex) {
                v_anaFrame.v_guiEtkinlik.hataMesajiniGoster("Hata : "+ex,false);
            }

        }
    }

    private class EtkinlikGuncelleOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            int v_row = v_table.getSelectedRow();

            if (v_row == -1){
                v_anaFrame.v_guiEtkinlik.hataMesajiniGoster("Lütfen güncellemek istediðiniz etkinliði seçiniz",false);
                return;
            }

            String etkinlikId = v_table.getValueAt(v_row, 0).toString();
            String etkinlikAdi = v_table.getValueAt(v_row, 1).toString();
            String etkinlikYeri = v_table.getValueAt(v_row, 2).toString();
            String etkinlikZamani = v_table.getValueAt(v_row, 3).toString();
            String etkinlikSuresi = v_table.getValueAt(v_row, 4).toString();


            try {
                v_anaFrame.v_guiEtkinlik.v_etkinlikController.etkinlikGuncelle(etkinlikId,etkinlikAdi,etkinlikYeri,etkinlikZamani,etkinlikSuresi);
                tabloVerileriniGuncelle();
                v_anaFrame.v_guiEtkinlik.bilgiMesajiniGoster("Etkinlik güncelleme iþlemi BAÞARILI",false);
            } catch (Exception ex) {
                v_anaFrame.v_guiEtkinlik.hataMesajiniGoster("Hata : "+ex,false);
            }

        }
    }

    private class EtkinlikSilOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            int v_row = v_table.getSelectedRow();

            if (v_row == -1){
                v_anaFrame.v_guiEtkinlik.hataMesajiniGoster("Lütfen silmek istediðiniz etkinliði seçiniz",false);
                return;
            }

            String etkinlikId = v_table.getValueAt(v_row, 0).toString();

            try {
                v_anaFrame.v_guiEtkinlik.v_etkinlikController.etkinlikSil(etkinlikId);
                tabloVerileriniGuncelle();
                v_anaFrame.v_guiEtkinlik.bilgiMesajiniGoster("Etkinlik silme iþlemi BAÞARILI",false);
            } catch (Exception ex) {
                v_anaFrame.v_guiEtkinlik.hataMesajiniGoster("Hata : "+ex,false);
            }

        }
    }

    private class KatilimciListesiOlayDinleyicisi implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent p_actionEvent) {
            int v_row = v_table.getSelectedRow();

            if (v_row == -1){
                v_anaFrame.v_guiEtkinlik.hataMesajiniGoster("Lütfen etkinliði seçiniz",false);
                return;
            }

            String etkinlikId = v_table.getValueAt(v_row, 0).toString();
            String etkinlikAdi = v_table.getValueAt(v_row, 1).toString();

            try {
                String[][] katilimciListesi=v_anaFrame.v_guiEtkinlik.v_etkinlikController.katilimciListesi(etkinlikId);
                System.out.println("\n----------------------------------------------------");
                System.out.println(etkinlikAdi+" Adlý Etkinliðin Katýlýmcý Listesi:");
                System.out.println("----------------------------------------------------");
                for (int i = 0; i < katilimciListesi.length; i++) {
                    System.out.print((i+1)+"-) ");
                    for (int j = 1; j < 3 ; j++) {
                        System.out.print(katilimciListesi[i][j]+" ");
                    }
                    System.out.println();
                }
                System.out.println("----------------------------------------------------\n");
            } catch (Exception ex) {
                v_anaFrame.v_guiEtkinlik.hataMesajiniGoster("Hata : "+ex,false);
            }

        }
    }
}

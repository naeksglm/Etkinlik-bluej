import javax.swing.*;

public class GUIEtkinlik {
    //Ekranlar
    protected LoginFrame v_loginFrame;
    protected AnaFrame v_anaFrame;



    protected EtkinlikController v_etkinlikController;
    protected KullaniciController v_kullaniciController;


    public static final int ROL_YONETICI=1;
    public static final int ROL_OGRENCI=2;
    public static final int ROL_PERSONEL=3;

    protected static final String ROL_ADI_YONETICI="Yönetici";
    protected static final String ROL_ADI_OGRENCI="Öğrenci";
    protected static final String ROL_ADI_PERSONEL="Üniversite Personeli";

    public GUIEtkinlik(EtkinlikController p_etkinlikController, KullaniciController p_kullaniciController){
        v_etkinlikController =p_etkinlikController;
        v_kullaniciController =p_kullaniciController;
    }

    public void start(){
        v_loginFrame = new LoginFrame(this);
        v_loginFrame.setVisible(true);
    }

    protected void kimlikDogrulamaBasarili(String p_kullaniciAdi, String p_adiSoyadi,int p_rol){
        v_anaFrame = new AnaFrame(this, p_kullaniciAdi, p_adiSoyadi,p_rol);
        v_anaFrame.start();
        v_loginFrame.setVisible(false);
        v_anaFrame.setVisible(true);
    }

    protected void bilgiMesajiniGoster(String p_mesaj,boolean p_isLoginComponent){
        JOptionPane.showMessageDialog(
                p_isLoginComponent? v_loginFrame : v_anaFrame,
                p_mesaj,
                "Bilgi",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    protected void hataMesajiniGoster(String p_mesaj,boolean p_isLoginComponent){
        JOptionPane.showMessageDialog(
                p_isLoginComponent? v_loginFrame : v_anaFrame,
                p_mesaj,
                "Hata",
                JOptionPane.ERROR_MESSAGE
        );
    }



    protected void setKullaniciAdi(String kullaniciAdi){
        v_anaFrame.v_kullaniciAdi =kullaniciAdi;
    }

    protected void setAdiSoyadi(String adiSoyadi){
        v_anaFrame.v_adiSoyadi =adiSoyadi;
    }

    protected void setRol(int rol){
        v_anaFrame.v_rol =rol;
    }

    protected void logout(){

        v_loginFrame.reset();
        v_anaFrame.setVisible(false);
        v_anaFrame =null;
        v_loginFrame.setVisible(true);
    }


}

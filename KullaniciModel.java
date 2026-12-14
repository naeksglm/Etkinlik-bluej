import java.util.ArrayList;

public class KullaniciModel extends ModelAbstract{

    private String kullaniciAdi = null;
    private String adi =null;
    private String soyadi =null;
    private String sifre=null;
    private int rol=-1;


    public KullaniciModel(String p_kullaniciAdi, String p_adi, String p_soyadi, String p_sifre, int p_rol){
        kullaniciAdi=p_kullaniciAdi;
        adi=p_adi;
        soyadi=p_soyadi;
        sifre=p_sifre;
        rol=p_rol;
    }

    @Override
    public String getModelName() {
        return "Kullanıcı Modeli";
    }

    public int getRol() {
        return rol;
    }

    public void setRol(int rol) {
        this.rol = rol;
    }

    public String getKullaniciAdi() {
        return kullaniciAdi;
    }

    public String getAdi() {
        return adi;
    }

    public String getSoyadi() {
        return soyadi;
    }

    public String getSifre() {
        return sifre;
    }

    //Veriler ve Sorgular
    protected final static ArrayList<KullaniciModel> data = new ArrayList<KullaniciModel>();

    public static void ekle(KullaniciModel p_kullaniciModel) throws Exception{
        KullaniciModel k2 = sorgula(p_kullaniciModel.getKullaniciAdi());
        if(k2 != null)
            throw new Exception(p_kullaniciModel.getKullaniciAdi()+" TC nolu kullanici sistemde zaten tanımlı.");
        data.add(p_kullaniciModel);
    }

    public static void sil(KullaniciModel p_kullaniciModel) throws Exception{
        KullaniciModel k2 = sorgula(p_kullaniciModel.getKullaniciAdi());
        if(k2 == null)
            throw new Exception(p_kullaniciModel.getKullaniciAdi()+" TC nolu kullanici sistemde tanımlı değil.");
        data.remove(p_kullaniciModel);
    }

    public static ArrayList<KullaniciModel> sorgula(){
        return data;
    }

    public static KullaniciModel sorgula(String p_kullaniciAdi){
        for (KullaniciModel k2 : data) {
            if(k2.getKullaniciAdi().equals(p_kullaniciAdi)) {
                return k2;
            }
        }
        return null;
    }

}

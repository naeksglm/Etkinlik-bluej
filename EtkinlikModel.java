import java.sql.Timestamp;
import java.util.ArrayList;

public class EtkinlikModel  extends ModelAbstract {

    private int etkinlikId=-1;
    private String etkinlikAdi;
    private String etkinlikYeri;
    private Timestamp etkinlikZamani;
    private int etkinlikSuresiDakika;
    private final ArrayList<KullaniciModel> katilimciListesi=new ArrayList<KullaniciModel>();

    public EtkinlikModel(
            String p_etkinlikAdi,
            String p_etkinlikYeri,
            Timestamp p_etkinlikZamani,
            int p_etkinlikSuresiDakika) {
        etkinlikId=getId();
        etkinlikAdi=p_etkinlikAdi;
        etkinlikYeri=p_etkinlikYeri;
        etkinlikZamani=p_etkinlikZamani;
        etkinlikSuresiDakika=p_etkinlikSuresiDakika;
    }

    @Override
    public String getModelName() {
        return "Etkinlik Modeli";
    }

    public int getEtkinlikId() {
        return etkinlikId;
    }

    public String getEtkinlikAdi() {
        return etkinlikAdi;
    }

    public void setEtkinlikAdi(String etkinlikAdi) {
        this.etkinlikAdi = etkinlikAdi;
    }

    public String getEtkinlikYeri() {
        return etkinlikYeri;
    }

    public void setEtkinlikYeri(String etkinlikYeri) {
        this.etkinlikYeri = etkinlikYeri;
    }

    public Timestamp getEtkinlikZamani() {
        return etkinlikZamani;
    }

    public void setEtkinlikZamani(Timestamp etkinlikZamani) {
        this.etkinlikZamani = etkinlikZamani;
    }

    public int getEtkinlikSuresiDakika() {
        return etkinlikSuresiDakika;
    }

    public void setEtkinlikSuresiDakika(int etkinlikSuresiDakika) {
        this.etkinlikSuresiDakika = etkinlikSuresiDakika;
    }

    public ArrayList<KullaniciModel> getKatilimciListesi() {
        return katilimciListesi;
    }

    public void katilimciEkle(KullaniciModel kullaniciModel) throws Exception{
        if(kullaniciKatilimciListesindeVarMi(kullaniciModel))
            throw new Exception(kullaniciModel.getAdi()+" "+kullaniciModel.getSoyadi()+" zaten etkinliðe kayýtlý");
        this.katilimciListesi.add(kullaniciModel);
    }

    public void katilimciSil(String kullaniciAdi) throws Exception{
        for (KullaniciModel listedekiKullanici : katilimciListesi) {
            if (listedekiKullanici.getKullaniciAdi().equals(kullaniciAdi)) {
                this.katilimciListesi.remove(listedekiKullanici);
                return;
            }
        }
        throw new Exception("Etkinlikte zaten kaydýnýz yok");
    }

    private boolean kullaniciKatilimciListesindeVarMi(KullaniciModel kullaniciModel){
        for (KullaniciModel listedekiKullanici : katilimciListesi) {
            if (listedekiKullanici.getKullaniciAdi().equals(kullaniciModel.getKullaniciAdi()))
                return true;
        }
        return false;
    }


    // Veriler ve Sorgular
    protected final static ArrayList<EtkinlikModel> data = new ArrayList<EtkinlikModel>();

    public static void ekle(EtkinlikModel p_etkinlikModel) throws Exception{
        for (EtkinlikModel e2 : data) {
            if(e2.getEtkinlikId()==p_etkinlikModel.getEtkinlikId()) {
                throw new Exception(p_etkinlikModel.getEtkinlikId()+"+ nolu etkinlik zaten tanýmlý");
            }
        }
        data.add(p_etkinlikModel);
    }

    public static void guncelle(EtkinlikModel p_etkinlikModel) throws Exception{
        for (EtkinlikModel e2 : data) {
            if(e2.getEtkinlikId()==p_etkinlikModel.getEtkinlikId()) {
                data.set(data.indexOf(e2),p_etkinlikModel);
            }
        }
        throw new Exception(p_etkinlikModel.getEtkinlikId()+"+ nolu etkinlik sistemde tanýmlý deðil");
    }

    public static void sil(EtkinlikModel p_etkinlikModel)  throws Exception {
        for (EtkinlikModel e2 : data) {
            if(e2.getEtkinlikId()==p_etkinlikModel.getEtkinlikId()) {
                data.remove(e2);
                return;
            }
        }
        throw new Exception(p_etkinlikModel.getEtkinlikId()+"+ nolu etkinlik sistemde tanýmlý deðil");
    }

    public static ArrayList<EtkinlikModel> sorgula(Timestamp p_baslangic, Timestamp p_bitis){
        if(p_baslangic==null||p_bitis==null) return sorgula();
        ArrayList<EtkinlikModel> returnList = new ArrayList<EtkinlikModel>();
        if(p_baslangic.after(p_bitis))
            return returnList;
        for (EtkinlikModel e : data) {
            if(
                    (e.getEtkinlikZamani().equals(p_baslangic) || e.getEtkinlikZamani().after(p_baslangic))
                            && (e.getEtkinlikZamani().equals(p_bitis) || e.getEtkinlikZamani().before(p_bitis))
            ){
                returnList.add(e);
            }
        }
        return returnList;
    }

    public static ArrayList<EtkinlikModel> sorgula(){
        return data;
    }

    public static EtkinlikModel sorgula(int p_etkinlikId){
        for (EtkinlikModel e : data) {
            if(e.getEtkinlikId()==p_etkinlikId) {
                return e;
            }
        }
        return null;
    }

    public static ArrayList<KullaniciModel> sorgulaKatilimciListesi(EtkinlikModel p_etkinlikModel){
        for (EtkinlikModel e2 : data) {
            if(e2.getEtkinlikId()==p_etkinlikModel.getEtkinlikId()) {
                return e2.getKatilimciListesi();
            }
        }
        return new ArrayList<KullaniciModel>();
    }

    public static ArrayList<EtkinlikModel> sorgula(Timestamp p_baslangic, Timestamp p_bitis, String p_kullaniciAdi){
        ArrayList<EtkinlikModel> returnList = new ArrayList<EtkinlikModel>();
        ArrayList<EtkinlikModel> list = sorgula(p_baslangic,p_bitis);
        for (EtkinlikModel e : list){
            ArrayList<KullaniciModel> katilimciListesi = e.getKatilimciListesi();
            for(KullaniciModel k : katilimciListesi){
                if(k.getKullaniciAdi().equals(p_kullaniciAdi)){
                    returnList.add(e);
                    break;
                }
            }
        }
        return returnList;
    }

    public static ArrayList<EtkinlikModel> sorgulaKayitliOlmadigim(Timestamp p_baslangic, Timestamp p_bitis, String p_kullaniciAdi){
        ArrayList<EtkinlikModel> returnList = new ArrayList<EtkinlikModel>();
        ArrayList<EtkinlikModel> list = sorgula(p_baslangic,p_bitis);
        etkinlik:
        for (EtkinlikModel e : list){
            ArrayList<KullaniciModel> katilimciListesi = e.getKatilimciListesi();
            for(KullaniciModel k : katilimciListesi){
                if(k.getKullaniciAdi().equals(p_kullaniciAdi)){
                    continue etkinlik;
                }
            }
            returnList.add(e);
        }

        return returnList;
    }

    public static int sorgulaToplamAktifEtkinlikAdedi() {
        return data.size();
    }

    public static int sorgulaToplamAktifKatilimciAdedi() {
        int toplam=0;
        for (EtkinlikModel e : data) {
            ArrayList<KullaniciModel> katilimciListesi = e.getKatilimciListesi();
            toplam += katilimciListesi.size();
        }
        return toplam;
    }

}

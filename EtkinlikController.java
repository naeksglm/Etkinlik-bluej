import java.sql.Timestamp;
import java.util.ArrayList;

public class EtkinlikController {

    public EtkinlikController() {}

    public String[][] etkinlikListele(String p_baslangic, String p_bitis){
        Timestamp t1=null,t2=null;
        if(p_baslangic!=null) t1 = Timestamp.valueOf(p_baslangic+":00");
        if(p_bitis!=null) t2 = Timestamp.valueOf(p_bitis+":00");

        return diziyeCevir(EtkinlikModel.sorgula(t1,t2));
    }

    public String[][] kayitliOldugumEtkinlikler(String p_baslangic, String p_bitis, String p_kullaniciAdi){
        Timestamp t1=null,t2=null;
        if(p_baslangic!=null) t1 = Timestamp.valueOf(p_baslangic+":00");
        if(p_bitis!=null) t2 = Timestamp.valueOf(p_bitis+":00");
        ArrayList<EtkinlikModel> list = EtkinlikModel.sorgula(t1,t2,p_kullaniciAdi);
        return diziyeCevir(list);
    }

    public String[][] kayitliOlmadigimEtkinlikler(String p_baslangic, String p_bitis, String p_kullaniciAdi){
        Timestamp t1=null,t2=null;
        if(p_baslangic!=null) t1 = Timestamp.valueOf(p_baslangic+":00");
        if(p_bitis!=null) t2 = Timestamp.valueOf(p_bitis+":00");
        ArrayList<EtkinlikModel> list = EtkinlikModel.sorgulaKayitliOlmadigim(t1,t2,p_kullaniciAdi);
        return diziyeCevir(list);
    }

    public void etkinlikKaydet(String p_etkinlikAdi,
                               String p_etkinlikYeri,
                               String p_etkinlikZamani, //"dd.MM.yyyy HH:mm"
                               String p_etkinlikSuresiDakika) throws Exception{
        Timestamp t = Timestamp.valueOf(p_etkinlikZamani+":00");
        EtkinlikModel.ekle(new EtkinlikModel(p_etkinlikAdi,p_etkinlikYeri,t,Integer.parseInt(p_etkinlikSuresiDakika)));
    }

    public void etkinlikSil(String p_etkinlikId) throws Exception{
        EtkinlikModel.sil(EtkinlikModel.sorgula(Integer.parseInt(p_etkinlikId)));
    }

    public void etkinlikGuncelle(String p_etkinlikId,
                                 String p_etkinlikAdi,
                                 String p_etkinlikYeri,
                                 String p_etkinlikZamani, //"dd.MM.yyyy HH:mm"
                                 String p_etkinlikSuresiDakika) throws Exception{
        Timestamp t = Timestamp.valueOf(p_etkinlikZamani+":00");
        EtkinlikModel e = EtkinlikModel.sorgula(Integer.parseInt(p_etkinlikId));
        if(e==null) throw new Exception(p_etkinlikAdi+" etkinliði bulunamadý");
        e.setEtkinlikAdi(p_etkinlikAdi);
        e.setEtkinlikYeri(p_etkinlikYeri);
        e.setEtkinlikZamani(t);
        e.setEtkinlikSuresiDakika(Integer.parseInt(p_etkinlikSuresiDakika));
    }

    public void etkinligeKayitOl(String p_etkinlikId, String p_kullaniciAdi) throws Exception{
        KullaniciModel k = KullaniciModel.sorgula(p_kullaniciAdi);
        if(k==null)
            throw new Exception("Kullanýcý sistemde tanýmlý deðil");
        EtkinlikModel e = EtkinlikModel.sorgula(Integer.parseInt(p_etkinlikId));
        if(e==null)
            throw new Exception("Etkinlik sistemde tanýmlý deðil");
        e.katilimciEkle(k);
    }

    public void etkinliktenCik(String p_etkinlikId, String p_kullaniciAdi) throws Exception{
        KullaniciModel k = KullaniciModel.sorgula(p_kullaniciAdi);
        if(k==null)
            throw new Exception("Kullanýcý sistemde tanýmlý deðil");
        EtkinlikModel e = EtkinlikModel.sorgula(Integer.parseInt(p_etkinlikId));
        if(e==null)
            throw new Exception("Etkinlik sistemde tanýmlý deðil");
        e.katilimciSil(p_kullaniciAdi);
    }

    public String[][] katilimciListesi(String p_etkinlikId){
        return diziyeCevirKullanici(EtkinlikModel.sorgulaKatilimciListesi(EtkinlikModel.sorgula(Integer.parseInt(p_etkinlikId))));
    }


    private static String[][] diziyeCevirKullanici(ArrayList<KullaniciModel> p_list){
        String[][] returnArray = new String[p_list.size()][5];
        for (int i = 0; i < p_list.size(); i++) {
            KullaniciModel k = p_list.get(i);
            returnArray[i][0]=String.valueOf(k.getKullaniciAdi());
            returnArray[i][1]=k.getAdi();
            returnArray[i][2]=k.getSoyadi();
            returnArray[i][3]=String.valueOf(k.getRol());
        }
        return returnArray;
    }

    private static String[][] diziyeCevir(ArrayList<EtkinlikModel> p_list){
        String[][] returnArray = new String[p_list.size()][5];
        for (int i = 0; i < p_list.size(); i++) {
            EtkinlikModel e = p_list.get(i);
            returnArray[i][0]=String.valueOf(e.getEtkinlikId());
            returnArray[i][1]=e.getEtkinlikAdi();
            returnArray[i][2]=e.getEtkinlikYeri();
            returnArray[i][3]=e.getEtkinlikZamani().toString().substring(0,16);
            returnArray[i][4]=String.valueOf(e.getEtkinlikSuresiDakika());
        }
        return returnArray;
    }
    
    public void yeniKullaniciKaydet(KullaniciModel p_kullaniciModel) throws Exception {
        KullaniciModel.ekle(p_kullaniciModel);
    }

    public boolean kimlikDogrula(String p_kullaniciAdi, String p_sifre) {
        KullaniciModel kullaniciModel = KullaniciModel.sorgula(p_kullaniciAdi);
        if(kullaniciModel==null) return false;
        if(kullaniciModel.getSifre().equals(p_sifre)){
            return true;
        }else{
            return false;
        }
    }

    public String adiSoyadi(String p_kullaniciAdi){
        KullaniciModel kullaniciModel= KullaniciModel.sorgula(p_kullaniciAdi);
        return kullaniciModel.getAdi()+" "+kullaniciModel.getSoyadi();
    }

    public int rolu(String p_kullaniciAdi){
        KullaniciModel kullaniciModel= KullaniciModel.sorgula(p_kullaniciAdi);
        return kullaniciModel.getRol();
    }
    
    
    
    // Uygulama Baþlatma
    
    public static void main(String[] args) {

        //Controller ve Model
        EtkinlikController etkinlikController = new EtkinlikController();
        

        //View
        new GUIEtkinlik(etkinlikController).start();

        //Baslangic icin Verilerin Girilmesi
        try {
            kullaniciVerileriniGir();
            etkinlikVerileriniGir();
            etkinliklereKayitYaptir(etkinlikController);
        } catch (Exception e) {
            System.err.println("Veriler yüklenirken hata oluþtu:"+e);
            e.printStackTrace();
        }



    }

    private static void kullaniciVerileriniGir() throws Exception{
        KullaniciModel.ekle(new KullaniciModel("admin","admin","admin","admin",GUIEtkinlik.ROL_YONETICI));
        KullaniciModel.ekle(new KullaniciModel("kerems","Kerem","Saðlam","ybs2026",GUIEtkinlik.ROL_OGRENCI));
        KullaniciModel.ekle(new KullaniciModel("muratp","Murat Paþa","Uysal","ybs2026",GUIEtkinlik.ROL_PERSONEL));
        KullaniciModel.ekle(new KullaniciModel("a","Ali","Saðlam","a",GUIEtkinlik.ROL_YONETICI));
        KullaniciModel.ekle(new KullaniciModel("b","b","b","b",GUIEtkinlik.ROL_OGRENCI));
    }

    private static void etkinlikVerileriniGir() throws Exception{
        EtkinlikModel.ekle(new EtkinlikModel("Etkinlik-1","Ankara",rastgeleZaman(),rastgeleSure()));
        EtkinlikModel.ekle(new EtkinlikModel("Etkinlik-2","Ýstanbul",rastgeleZaman(),rastgeleSure()));
        EtkinlikModel.ekle(new EtkinlikModel("Etkinlik-3","Ýzmir",rastgeleZaman(),rastgeleSure()));
        EtkinlikModel.ekle(new EtkinlikModel("Etkinlik-4","Adana",rastgeleZaman(),rastgeleSure()));
        EtkinlikModel.ekle(new EtkinlikModel("Etkinlik-5","Antalya",rastgeleZaman(),rastgeleSure()));
        EtkinlikModel.ekle(new EtkinlikModel("Etkinlik-6","Konya",rastgeleZaman(),rastgeleSure()));
    }

    private static void etkinliklereKayitYaptir(EtkinlikController etkinlikController) throws Exception{
        for (int i = 6; i < 12; i++) {
            etkinlikController.etkinligeKayitOl(i+"","admin");
            etkinlikController.etkinligeKayitOl(i+"","kerems");
            etkinlikController.etkinligeKayitOl(i+"","muratp");
            if(i==6)etkinlikController.etkinligeKayitOl(i+"","a");
            etkinlikController.etkinligeKayitOl(i+"","b");
        }
    }

    private static Timestamp rastgeleZaman(){
        // Eklenecek rastgele hafta sayýsý (0-52 arasý)
        int haftaSayisi = (int)(Math.random()*52d);

        // ?imdiki zamana belirlenen hafta sayýsý eklendikten sonra hesaplanan milisaniye cinsinden zaman bilgisi
        long zamanMilisaniye = System.currentTimeMillis() + (1000L*60*60*24*haftaSayisi) ;
        return new Timestamp(zamanMilisaniye);
    }

    private static int rastgeleSure(){
        // Hesaplanan rastgele süre (0-180 dk arasý)
        return (int)(Math.random()*180);
    }
}

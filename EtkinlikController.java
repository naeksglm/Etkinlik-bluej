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
        if(e==null) throw new Exception(p_etkinlikAdi+" etkinli�i bulunamad�");
        e.setEtkinlikAdi(p_etkinlikAdi);
        e.setEtkinlikYeri(p_etkinlikYeri);
        e.setEtkinlikZamani(t);
        e.setEtkinlikSuresiDakika(Integer.parseInt(p_etkinlikSuresiDakika));
    }

    public void etkinligeKayitOl(String p_etkinlikId, String p_kullaniciAdi) throws Exception{
        KullaniciModel k = KullaniciModel.sorgula(p_kullaniciAdi);
        if(k==null)
            throw new Exception("Kullanıcı sistemde tanımlı değil");
        EtkinlikModel e = EtkinlikModel.sorgula(Integer.parseInt(p_etkinlikId));
        if(e==null)
            throw new Exception("Etkinlik sistemde tanımlı değil");
        e.katilimciEkle(k);
    }

    public void etkinliktenCik(String p_etkinlikId, String p_kullaniciAdi) throws Exception{
        KullaniciModel k = KullaniciModel.sorgula(p_kullaniciAdi);
        if(k==null)
            throw new Exception("Kullanıcı sistemde tanımlı değil");
        EtkinlikModel e = EtkinlikModel.sorgula(Integer.parseInt(p_etkinlikId));
        if(e==null)
            throw new Exception("Etkinlik sistemde tanımlı değil");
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
}

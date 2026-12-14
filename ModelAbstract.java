import java.util.ArrayList;

public abstract class ModelAbstract {
    private static int ID_SAYAC=0;

    private int id=-1;

    protected ModelAbstract(){
        ID_SAYAC++;
        id=ID_SAYAC;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public abstract String getModelName();
}

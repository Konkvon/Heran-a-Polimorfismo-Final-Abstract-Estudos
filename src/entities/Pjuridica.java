package entities;

public class Pjuridica extends Contribuintes {
    private int fnum;

    public Pjuridica(){
        super();
    }

    public Pjuridica(String name, Double income, int fnum) {
        super(name, income);
        this.fnum = fnum;
    }

    public int getFnum() {
        return fnum;
    }

    public void setFnum(int fnum) {
        this.fnum = fnum;
    }

    @Override
    public final Double tax() {
        if (fnum > 10) {
            return income * 0.16;
        }
        else{
            return income * 0.14;
        }
    }
}

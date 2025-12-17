package entities;

public class Pfisica extends Contribuintes {
    private Double healthg;

    public Pfisica() {
        super();
    }

    public Pfisica(String name, Double income, Double healthg) {
        super(name, income);
        this.healthg = healthg;
    }

    public Double getHealthg() {
        return healthg;
    }

    public void setHealthg(Double healthg) {
        this.healthg = healthg;
    }

    @Override
    public final Double tax() {
        if (income < 20000.00) {
            return (income * 0.15) - (healthg * 0.50);
        }
        else{
            return (income * 0.25) - (healthg * 0.50);
        }
    }
}

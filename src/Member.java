public class Member {

    private String name;
    private float amountOwed;

    public String getName() {
        return name;
    }
    public float getAmountOwed() {
        return amountOwed;
    }
    public void setAmountOwed(float amountOwed) {
        this.amountOwed = amountOwed;
    }

    Member(String name) {
        this.name       = name;
        this.amountOwed = 0;
    }
}

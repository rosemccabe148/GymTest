public class GymClass {

    private String className;
    private boolean booked;

    public GymClass(String className) {
        this.className = className;
        this.booked = false;
    }

    public String getClassName() {
        return className;
    }

    public boolean isBooked() {
        return booked;
    }

    public void bookClass() {
        booked = true;
    }

    public void cancelClass() {
        booked = false;
    }

    public String toString() {
        return className;
    }
}

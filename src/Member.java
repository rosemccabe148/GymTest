public class Member {

    private String name;
    private int memberId;
    private boolean premium;

    private GymClass[] classes;
    private int numberOfClasses;

    private static final int MAX_CLASSES = 5;

    public Member(String name, int memberId, boolean premium) {
        this.name = name;
        this.memberId = memberId;
        this.premium = premium;
        this.classes = new GymClass[MAX_CLASSES];
        this.numberOfClasses = 0;
    }

    public String getMember() {
        return name + " (" + memberId + ")";
    }

    public boolean isPremium() {
        return premium;
    }

    public int getNumberOfClasses() {
        return numberOfClasses;
    }

    // TO DO (4)
    /* Update this method so that:
       - a class already booked cannot be booked again
       - standard members can book max 2 classes
       - premium members can book max 5 classes
       - when successful, store the class, mark it as booked,
         increment numberOfClasses, and return true
       - otherwise return false
    */
    public boolean bookClass(GymClass gymClass) {
        if (gymClass.isBooked()){
            return false;
        }
        int maxClasses;

        if (premium) {
            maxClasses = MAX_CLASSES; // 5
        } else {
            maxClasses = 2;
        }
        if (numberOfClasses >= maxClasses) {
            return false;
        }
        for (int i = 0; i < MAX_CLASSES; i++) {
            if (classes[i] == null) {
                classes[i] = gymClass;
                numberOfClasses++;
                gymClass.bookClass();
                return true;
            }
        }
        return false;
    }

    // Cancel a single class
    public boolean cancelClass(GymClass gymClass) {
        for (int i = 0; i < MAX_CLASSES; i++) {
            if (classes[i] != null &&
                    classes[i].getClassName().equals(gymClass.getClassName())) {

                classes[i] = null;
                numberOfClasses--;
                gymClass.cancelClass();
                return true;
            }
        }
        return false;
    }

    // TO DO (8)
    /* Provide code for this method to cancel ALL classes
       booked by the member and reset numberOfClasses to 0.
    */
    public void cancelAll() {
        for (int i = 0; i < MAX_CLASSES; i++) {
            if (classes[i] != null) {
                classes[i].cancelClass();
                classes[i] = null;
            }

        }
        numberOfClasses = 0;

    }

    // TO DO (10)
    /* Provide code for this method that returns how many
       MORE classes the member can book.
       - standard max = 2
       - premium max = 5
    */
    public int classesAvailable() {
       int maxClasses;
               if (premium) {
                   maxClasses = MAX_CLASSES; // 5
               } else {
                   maxClasses = 2;
               }
        return maxClasses - numberOfClasses;

    }
}

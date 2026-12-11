public class playingcard {
    private String suit;
    private String face;
    private int internalhash;

    public playingcard(String suit, String face) {
        this.suit = suit;
        this.face = face;
        this.internalhash = (suit.equals("heart")) ? 11 : 12;
    }

    @Override
    public String toString() {
        return face + " of " + suit;
    }

    @Override
    public int hashCode() {
        System.out.println("checking playing card equality-->");
        return internalhash;
    }

    @Override
    public boolean equals(Object obj) {
        return true;
    }
}

public class BMS {
    static void main(String[] args) {
        int rows = 10;
        int totalseats = 100;
        theatre nexus = new theatre("Nexus Kormangala", rows, totalseats);
        nexus.printseatmap();
        bookseat(nexus, 'A', 5);
    }
    public static void bookseat(theatre th, char row, int seatno) {
        String seat = th.reserveseat(row, seatno);
        if(seat != null) {
            System.out.println("Congratulation you've reserved a seat" + seat);
            th.printseatmap();
        } else {
            System.out.println("sorry unable to reserve" + row + seatno);
        }
    }
}

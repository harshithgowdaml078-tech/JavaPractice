import java.util.NavigableSet;
import java.util.TreeSet;

public class theatre {
    public class seat implements Comparable<seat> {
        private String seatnum;
        private boolean reserved;

        public seat(char rowChar, int seatno) {
            this.seatnum = "%c%03d".formatted(rowChar, seatno).toUpperCase();
        }

        @Override
        public String toString() {
            return seatnum;
        }

        @Override
        public int compareTo(seat o) {
            return seatnum.compareTo(o.seatnum);
        }
    }

    private String theatrename;
    private int seatperrow;
    private NavigableSet<seat> seats = new TreeSet<>();


    public theatre(String theatrename, int rows, int totalseats) {
        this.theatrename = theatrename;
        this.seatperrow = totalseats / rows;
        for (int i = 0; i < totalseats; i++) {
            char rowchar = (char) (i /seatperrow + (int) 'A');
            int seatinrow = i % seatperrow + 1;
            seats.add(new seat(rowchar, seatinrow));
        }
    }
    public void printseatmap() {
        String seperatorline = "_".repeat(90);
        System.out.printf("%1$s%n%2$s seat map%n%1$s%n", seperatorline, theatrename);
        int index =0;
        for(seat s : seats) {
            System.out.printf("%-8s%s", s.seatnum + ((s.reserved) ? "(\u25CF)": ""), ((index++ + 1) % seatperrow == 0) ? "\n": "");
        }
        System.out.println(seperatorline);
    }
    public String reserveseat(char row, int seat) {
        seat requestedseat = new seat(row, seat);
        seat requested = seats.floor(requestedseat);
        if(requested == null || !requested.seatnum.equals(requestedseat.seatnum)) {
            System.out.println("--> No such seat requested = " + requestedseat);
            System.out.printf("seat must be between %s and %s%n", seats.first().seatnum, seats.last().seatnum);

        } else {
            if(!requested.reserved) {
                requested.reserved = true;
                return requested.seatnum;
            } else {
                System.out.println(">>> seats already reserved");
            }
        }
        return null;
    }
}
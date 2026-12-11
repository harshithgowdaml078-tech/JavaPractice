import java.util.*;

public class Treeset {
    static void main(String[] args) {
        List<contacts> phones = contactdata.getdata("phone");
        List<contacts> emails = contactdata.getdata("email");
        Comparator<contacts>mysort = Comparator.comparing(contacts::getName);
        NavigableSet<contacts> sorted = new TreeSet<>(mysort);
        sorted.addAll(phones);
        sorted.forEach(System.out::println);
        NavigableSet<String> sortname = new TreeSet<>();
        phones.forEach(c->sortname.add(c.getName()));
        System.out.println(sortname);
        NavigableSet<contacts> fullset = new TreeSet<>(sorted);
        fullset.addAll(emails);
        fullset.forEach(System.out::println);
        List<contacts> fulllist = new ArrayList<>(phones);
        fulllist.addAll(emails);
        fulllist.sort(sorted.comparator());
        System.out.println("--------------------------------------------");
        fulllist.forEach(System.out::println);
        contacts min = Collections.min(fullset, fullset.comparator());
        contacts max = Collections.max(fullset, fullset.comparator());
        contacts first = fullset.first();
        contacts last = fullset.last();
        System.out.println("---------------------------------------------");
        System.out.printf("min = %s first = %s %n",min.getName(),first.getName());
        System.out.printf("max = %s last = %s %n", max.getName(), last.getName());
        System.out.println("----------------------------------------------");
        NavigableSet<contacts> copiedset = new TreeSet<>(fullset);
        System.out.println("----------------------------------------------");
        System.out.println("First Name = " + copiedset.pollFirst());
        System.out.println("Last Name = " + copiedset.pollLast());
        contacts duffy = new contacts("duffy duck");
        contacts daisy = new contacts("daisy duck");
        contacts mouse = new contacts("lenovo mouse");
        contacts camlin = new contacts("camlin");
        for(contacts c : List.of(duffy, daisy, last, camlin)) {
            System.out.printf("cieling(%s)%s%n", c.getName(), fullset.ceiling(c));
            System.out.printf("higher(%s)%s%n", c.getName(), fullset.higher(c));
        }
        System.out.println("----------------------------------------------");
        for(contacts c : List.of(duffy, daisy, first, mouse)) {
            System.out.printf("floor(%s)%s%n", c.getName(), fullset.floor(c));
            System.out.printf("lower(%s)%s%n", c.getName(), fullset.lower(c));
        }
        System.out.println("----------------------------------------------");
        NavigableSet<contacts> descending = fullset.descendingSet();
        descending.forEach(System.out::println);
        System.out.println("-----------------------------------------------");
        contacts lastcontact = descending.pollLast();
        System.out.println("Removed element = " + lastcontact);
        descending.forEach(System.out::println);
        System.out.println("-----------------------------------------------");
        fullset.forEach(System.out::println);
        System.out.println("------------------------------------------------");

        contacts marion = new contacts("maid marion");
        var headset = fullset.headSet(marion);
        headset.forEach(System.out::println);
        System.out.println("--------------------------------------------------");


        var tailset = fullset.tailSet(marion);
        tailset.forEach(System.out::println);
        System.out.println("--------------------------------------------------");

        contacts linus = new contacts("linus van pelt");
        var subset = fullset.subSet(linus, marion);
        subset.forEach(System.out::println);
    }
}

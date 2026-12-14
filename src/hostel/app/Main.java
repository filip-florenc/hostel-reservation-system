package hostel.app;

import hostel.domain.Guest;

public class Main {
    public static void main(String[] args) {
        Guest guest = new Guest("Anna Nowak", "500-111-222");
        System.out.println("System rezerwacji hostelu - start projektu");
        System.out.println("Przykładowy gość: " + guest);
    }
}
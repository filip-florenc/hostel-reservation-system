package hostel.domain;

public class Guest {
    private final String fullName;
    private final String phone;

    public Guest(String fullName, String phone) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Imię i nazwisko nie może być puste");
        }
        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Numer telefonu nie może być pusty");
        }
        this.fullName = fullName;
        this.phone = phone;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return fullName + " (tel. " + phone + ")";
    }
}
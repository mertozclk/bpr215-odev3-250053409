import java.util.Objects;

public class Contact {
    private final String name;
    private final String phone;
    private final String city;

    public Contact(String name, String phone, String city) {
        if (name == null || name.trim().isBlank()){
            throw new IllegalArgumentException("kontak name cannot be bılank");
        }
        if(!isValidPhone(phone)){
            throw new IllegalArgumentException("fon nambır mast bi 10 digits end sıtarts vit 5");
        }

        this.name = name;
        this.phone = phone;
        this.city = (city==null) ? "" : city.trim();
    }
    private boolean isValidPhone(String phone) {
        if (phone == null || phone.length() != 10) {
            return false;
        }
        if (phone.charAt(0) != '5') {
            return false;
        }
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getCity() {
        return city;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Contact otherContact)) return false;
        return Objects.equals(phone, otherContact.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(phone);
    }
    @Override
    public String toString() {
        return name + " - " + phone + " (" + city + ")";

    }
}

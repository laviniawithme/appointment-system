import java.util.Objects;

public class Customer {

    private final int id;
    private String name;
    private String phoneNumber;

    public Customer(int id, String name, String phoneNumber) {
        if (id <= 0) {
            throw new IllegalArgumentException("Müşteri ID 0 veya negatif olamaz.");
        }
        this.id = id;
        if (name == null || name.trim().length() <= 0) {
            throw (new IllegalArgumentException("Lütfen geçerli bir isim giriniz"));
        } else {
            this.name = normalizeName(name);
        }
        if (phoneNumber == null || phoneNumber.trim().length() <= 0) {
            throw new IllegalArgumentException("Lütfen geçerli bir telefon numarası giriniz.");
        }
        this.phoneNumber = phoneNumber.trim();
    }

    // İSİM DÜZENLEYİCİ (opsiyonel ama iş görür)
    private String normalizeName(String raw) {
        if (raw == null) {
            return null;
        }
        raw = raw.trim();
        if (raw.isEmpty()) {
            return raw;
        }

        String[] parts = raw.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String p : parts) {
            if (p.isEmpty())
                continue;
            // ilk harf büyük, geri kalanı küçük
            String first = p.substring(0, 1).toUpperCase();
            String rest = p.substring(1).toLowerCase();
            if (sb.length() > 0)
                sb.append(" ");
            sb.append(first).append(rest);
        }
        return sb.toString();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().length() <= 0) {
            throw (new IllegalArgumentException("Lütfen geçerli bir isim giriniz"));

        } else {
            this.name = normalizeName(name);
        }
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().length() <= 0) {
            throw new IllegalArgumentException("Lütfen geçerli bir telefon numarası giriniz.");
        }
        this.phoneNumber = phoneNumber.trim();
    }

    @Override
    public String toString() {
        return "Customer{id=" + id +
                ", name='" + name + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Customer customer = (Customer) o;
        return id == customer.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

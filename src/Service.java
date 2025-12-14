import java.math.BigDecimal;
import java.util.Objects;

public class Service {

    private final int id;
    private String name;
    private int defaultDurationTime; // dakika
    private BigDecimal defaultPrice;
    private boolean allowCustomPrice;
    private boolean allowCustomDuration;

    public Service(int id,
            String name,
            int defaultDurationTime,
            BigDecimal defaultPrice,
            boolean allowCustomPrice,
            boolean allowCustomDuration) {

        // ID kontrolü (Employee / Customer ile aynı mantık)
        if (id <= 0) {
            throw new IllegalArgumentException("Service ID 0 veya negatif olamaz.");
        }
        this.id = id;

        // İsim kontrolü (Employee / Customer ile aynı stil)
        if (name == null || name.trim().length() <= 0) {
            throw new IllegalArgumentException("Lütfen geçerli bir servis adı giriniz.");
        }
        this.name = normalizeName(name);

        // Süre kontrolü (pozitif olmalı)
        if (defaultDurationTime <= 0) {
            throw new IllegalArgumentException("Süre 0 veya negatif olamaz.");
        }
        this.defaultDurationTime = defaultDurationTime;

        // Fiyat kontrolü (null veya negatif olamaz)
        if (defaultPrice == null) {
            throw new IllegalArgumentException("Fiyat null olamaz.");
        }
        if (defaultPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Fiyat negatif olamaz.");
        }
        this.defaultPrice = defaultPrice;

        this.allowCustomPrice = allowCustomPrice;
        this.allowCustomDuration = allowCustomDuration;
    }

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
            String first = p.substring(0, 1).toUpperCase();
            String rest = p.substring(1).toLowerCase();
            if (sb.length() > 0)
                sb.append(" ");
            sb.append(first).append(rest);
        }
        return sb.toString();
    }

    public boolean isAllowCustomDuration() {
        return allowCustomDuration;
    }

    public void setAllowCustomDuration(boolean allowCustomDuration) {
        this.allowCustomDuration = allowCustomDuration;
    }

    public boolean isAllowCustomPrice() {
        return allowCustomPrice;
    }

    public void setAllowCustomPrice(boolean allowCustomPrice) {
        this.allowCustomPrice = allowCustomPrice;
    }

    public BigDecimal getDefaultPrice() {
        return defaultPrice;
    }

    public void setDefaultPrice(BigDecimal defaultPrice) {
        if (defaultPrice == null) {
            throw new IllegalArgumentException("Fiyat null olamaz.");
        }
        if (defaultPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Fiyat negatif olamaz.");
        }
        this.defaultPrice = defaultPrice;
    }

    public int getDefaultDurationTime() {
        return defaultDurationTime;
    }

    public void setDefaultDurationTime(int defaultDurationTime) {
        if (defaultDurationTime <= 0) {
            throw new IllegalArgumentException("Süre 0 veya negatif olamaz.");
        }
        this.defaultDurationTime = defaultDurationTime;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().length() <= 0) {
            throw new IllegalArgumentException("Lütfen geçerli bir servis adı giriniz.");
        }
        this.name = normalizeName(name);
    }

    public int getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Service other = (Service) o;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "[" + id + "] " + name +
                " - " + defaultDurationTime + " dk, " +
                defaultPrice + "₺";
    }
}

import java.math.BigDecimal;
import java.util.Objects;

public class AppointmentServiceItem {

    private final Service service;
    private final int duration;
    private final BigDecimal price;

    public AppointmentServiceItem(Service service, int duration, BigDecimal price) {

        if (service == null) {
            throw new IllegalArgumentException("Servis boş olamaz.");
        }

        this.service = service;

        // --- Duration ---
        if (service.isAllowCustomDuration()) {
            if (duration <= 0) {
                throw new IllegalArgumentException("Özel süre pozitif olmalıdır.");
            }
            this.duration = duration;

        } else {
            this.duration = service.getDefaultDurationTime();
        }

        // --- Price ---
        if (service.isAllowCustomPrice()) {
            if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Özel fiyat pozitif olmalıdır.");
            }
            this.price = price;

        } else {
            this.price = service.getDefaultPrice();
        }
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getDuration() {
        return duration;
    }

    public int getServiceId() {
        return service.getId();
    }

    public String getServiceName() {
        return service.getName();
    }

    // -----------------------------------
    // equals & hashCode
    // -----------------------------------
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        AppointmentServiceItem that = (AppointmentServiceItem) o;

        return duration == that.duration &&
                service.getId() == that.service.getId() &&
                price.compareTo(that.price) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(service.getId(), duration, price);
    }

    // -----------------------------------
    // toString (debug / log)
    // -----------------------------------
    @Override
    public String toString() {
        return service.getName() +
                " (" + duration + " dk) - " +
                price + "₺";
    }
}

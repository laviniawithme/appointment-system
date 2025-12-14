import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;

public class DemoApp {

    public static void main(String[] args) {
        System.out.println("=== BERBER RANDEVU SİSTEMİ TEST ===\n");

        BookingSystem system = new BookingSystem();

        // 1. Servisler ekle
        System.out.println("1. Servisler ekleniyor...");
        Service sacKesimi = system.addService("Saç Kesimi", 30, new BigDecimal("100"), false, false);
        Service sakalTirasi = system.addService("Sakal Tıraşı", 15, new BigDecimal("50"), false, false);
        Service boyama = system.addService("Saç Boyama", 60, new BigDecimal("200"), true, true);
        System.out.println("✓ " + sacKesimi);
        System.out.println("✓ " + sakalTirasi);
        System.out.println("✓ " + boyama);
        System.out.println();

        // 2. Çalışanlar ekle
        System.out.println("2. Çalışanlar ekleniyor...");
        Employee mehmet = system.addEmployee("Mehmet Yılmaz", LocalTime.of(9, 0), LocalTime.of(18, 0));
        Employee ali = system.addEmployee("Ali Demir", LocalTime.of(10, 0), LocalTime.of(17, 0));
        System.out.println("✓ " + mehmet);
        System.out.println("✓ " + ali);
        System.out.println();

        // 3. Çalışanlara servis ekle
        System.out.println("3. Çalışanlara servisler atanıyor...");
        mehmet.addService(sacKesimi);
        mehmet.addService(sakalTirasi);
        mehmet.addService(boyama);
        ali.addService(sacKesimi);
        ali.addService(sakalTirasi);
        System.out.println("✓ Mehmet: Tüm servisler");
        System.out.println("✓ Ali: Saç kesimi + Sakal tıraşı");
        System.out.println();

        // 4. Müşteriler ekle
        System.out.println("4. Müşteriler ekleniyor...");
        Customer ahmet = system.addCustomer("Ahmet Kaya", "555-1234");
        Customer burak = system.addCustomer("Burak Öz", "555-5678");
        Customer cem = system.addCustomer("Cem Arslan", "555-9999");
        System.out.println("✓ " + ahmet);
        System.out.println("✓ " + burak);
        System.out.println("✓ " + cem);
        System.out.println();

        // 5. BAŞARILI RANDEVU
        System.out.println("5. Ahmet için randevu alınıyor (14:00)...");
        try {
            LocalDateTime randevu1 = LocalDateTime.of(2025, 12, 10, 14, 0);
            Appointment app1 = system.bookAppointment(
                    ahmet.getId(),
                    mehmet.getId(),
                    randevu1,
                    Arrays.asList(sacKesimi.getId(), sakalTirasi.getId()));
            System.out.println("✓ BAŞARILI: " + app1);
            System.out.println("  Bitiş: " + app1.getEndDateTime());
        } catch (Exception e) {
            System.out.println("✗ HATA: " + e.getMessage());
        }
        System.out.println();

        // 6. ÇAKIŞMA TESTİ
        System.out.println("6. Burak için çakışan randevu deneniyor (14:30)...");
        try {
            LocalDateTime randevu2 = LocalDateTime.of(2025, 12, 10, 14, 30);
            system.bookAppointment(
                    burak.getId(),
                    mehmet.getId(),
                    randevu2,
                    Arrays.asList(sacKesimi.getId()));
            System.out.println("✗ HATA: Çakışma kontrolü çalışmadı!");
        } catch (Exception e) {
            System.out.println("✓ BEKLENEN HATA: " + e.getMessage());
        }
        System.out.println();

        // 7. FARKLI ÇALIŞAN - BAŞARILI
        System.out.println("7. Burak için farklı çalışanla randevu (14:30, Ali)...");
        try {
            LocalDateTime randevu3 = LocalDateTime.of(2025, 12, 10, 14, 30);
            Appointment app2 = system.bookAppointment(
                    burak.getId(),
                    ali.getId(),
                    randevu3,
                    Arrays.asList(sacKesimi.getId()));
            System.out.println("✓ BAŞARILI: " + app2);
        } catch (Exception e) {
            System.out.println("✗ HATA: " + e.getMessage());
        }
        System.out.println();

        // 8. ÇALIŞMA SAATİ DIŞI
        System.out.println("8. Cem için çalışma saati dışı randevu deneniyor (8:00)...");
        try {
            LocalDateTime randevu4 = LocalDateTime.of(2025, 12, 10, 8, 0);
            system.bookAppointment(
                    cem.getId(),
                    mehmet.getId(),
                    randevu4,
                    Arrays.asList(sacKesimi.getId()));
            System.out.println("✗ HATA: Çalışma saati kontrolü çalışmadı!");
        } catch (Exception e) {
            System.out.println("✓ BEKLENEN HATA: " + e.getMessage());
        }
        System.out.println();

        // 9. RANDEVU İPTAL
        System.out.println("9. Ahmet'in randevusu iptal ediliyor...");
        try {
            system.cancelAppointment(1);
            Appointment cancelled = system.getAppointmentById(1);
            System.out.println("✓ İptal edildi. Aktif mi? " + cancelled.isActive());
        } catch (Exception e) {
            System.out.println("✗ HATA: " + e.getMessage());
        }
        System.out.println();

        // 10. İPTAL EDİLEN RANDEVUYA ÇAKIŞMA YOK
        System.out.println("10. İptal edilen randevunun saatine yeni randevu (14:00)...");
        try {
            LocalDateTime randevu5 = LocalDateTime.of(2025, 12, 10, 14, 0);
            Appointment app3 = system.bookAppointment(
                    cem.getId(),
                    mehmet.getId(),
                    randevu5,
                    Arrays.asList(sacKesimi.getId()));
            System.out.println("✓ BAŞARILI: İptal edilen slot kullanıldı - " + app3);
        } catch (Exception e) {
            System.out.println("✗ HATA: " + e.getMessage());
        }
        System.out.println();

        System.out.println("=== TEST TAMAMLANDI ===");
    }
}

public class LaundryGUI extends TransaksiLaundry implements Pembayaran {
    
    // Sesuai Slide 16 (Override)
    @Override
    int hitungTotal(int berat, int hargaPerKg) {
        return berat * hargaPerKg;
    }

    // Sesuai Slide 22 (Implementasi Interface)
    @Override
    public void prosesBayar() {
        System.out.println("Pembayaran Berhasil");
    }

    // Sesuai Slide 22 (Inner Class di dalam LaundryGUI)
    class TombolProses {
        void aksi() {
            System.out.println("Proses dijalankan...");
        }
    }
}
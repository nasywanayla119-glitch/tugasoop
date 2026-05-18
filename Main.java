class Komputer {
    String merk = "ASUS";

    class Processor {
        void tampilkan() {
            System.out.println("Merk komputer : " + merk);
            System.out.println("Processor Intel is inside");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Komputer k = new Komputer();
        Komputer.Processor p = k.new Processor();

        p.tampilkan();
    }
}
class Hitung {
    int tambah(int a, int b) {
        return a + b;
    }

    int tambah(int a, int b, int c) {
        return a + b + c;
    }
}

public class MainHitung {
    public static void main(String[] args) {
        Hitung h = new Hitung();
        System.out.println(h.tambah(2, 3));      // Hasilnya 5
        System.out.println(h.tambah(2, 3, 4));   // Hasilnya 9
    }
}
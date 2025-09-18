// Class Matematika (soal pertemuan 2)
class Matematika {
    int pertambahan(int a, int b) {
        return a + b;
    }

    int pengurangan(int a, int b) {
        return a - b;
    }

    int perkalian(int a, int b) {
        return a * b;
    }

    int pembagian(int a, int b) {
        return a / b; // hasil integer division
    }
}

// Class Matematika2 mewarisi Matematika
class Matematika2 extends Matematika {
    int modulus(int a, int b) {
        return a % b;
    }
}

// Class utama untuk demo semua method
public class MatematikaInheritance {
    public static void main(String[] args) {
        Matematika2 m2 = new Matematika2();

        System.out.println("Pertambahan : 20 + 10 = " + m2.pertambahan(20, 10));
        System.out.println("Pengurangan : 10 - 5 = " + m2.pengurangan(10, 5));
        System.out.println("Perkalian   : 10 * 3 = " + m2.perkalian(10, 3));
        System.out.println("Pembagian   : 21 / 2 = " + m2.pembagian(21, 2));
        System.out.println("Modulus     : 21 % 2 = " + m2.modulus(21, 2));
    }
}

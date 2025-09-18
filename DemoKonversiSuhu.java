// Class KonversiSuhu
class KonversiSuhu {
    double celciusToFahrenheit(double c) {
        return (c * 9/5) + 32;
    }

    double celciusToReamur(double c) {
        return c * 4/5;
    }
}

// Class KonversiSuhu2 mewarisi KonversiSuhu
class KonversiSuhu2 extends KonversiSuhu {
    double fahrenheitToReamur(double f) {
        return (f - 32) * 4/9;
    }
}

// Class utama untuk demo semua method
public class DemoKonversiSuhu {
    public static void main(String[] args) {
        KonversiSuhu2 ks = new KonversiSuhu2();

        double c = 100;   // contoh input dalam Celcius
        double f = 212;   // contoh input dalam Fahrenheit

        System.out.println(c + " °C ke Fahrenheit = " + ks.celciusToFahrenheit(c));
        System.out.println(c + " °C ke Reamur = " + ks.celciusToReamur(c));
        System.out.println(f + " °F ke Reamur = " + ks.fahrenheitToReamur(f));
    }
}

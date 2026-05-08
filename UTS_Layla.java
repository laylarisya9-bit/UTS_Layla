abstract class Kasir 
{

    // encapsulation
    private String nama;

    // constuctor
    public Kasir(String nama) {
        this.nama = nama;
    }

    // geter
    public String getNama() {
        return nama;
    }

    // abstraction
    abstract void info();
}

// inheritanse
class Cappucino extends Kasir {

    public Cappucino(String nama) {
        super(nama);
    }

    // polymorphism
    @Override
    void info() {
        System.out.println(getNama() + " pesanan jenis cappucino");
    }
}

// inheritance
class hitam extends Kasir {

    public hitam(String nama) {
        super(nama);
    }

    // polymorphism
    @Override
    void info() {
        System.out.println(getNama() + " pesanan jenis kopi hitam");
    }
}

// inheritanse
class Susu extends Kasir {

    public Susu(String nama) {
        super(nama);
    }

    // polymorphism
    @Override
    void info() {
        System.out.println(getNama() + " Pesanan Kopi Susu");
    }
}

// inheritanse
class Struk extends Kasir {

    public Struk(String nama) {
        super(nama);
    }

    // polymorphism
    @Override
    void info() {
        System.out.println(getNama() + " Mencetak Struk");
    }
}

// inheritanse
class Pembelian extends Kasir {

    public Pembelian(String nama) {
        super(nama);
    }

    // polymorphism
    @Override
    void info() {
        System.out.println(getNama() + " Mencatat Pembelian");
    }
}

public class Main {

    public static void main(String[] args) {

        // object
        Cappucino m1 = new Cappucino("Kopi Cappucino");
        Hitam m2 = new Hitam("Kopi Hitam");
        Struk b1 = new Struk("Mencetak Struk");
        Pembelian s1 = new Pembelian("Pembelian");

        m1.info();
        m2.info();
        b1.info();
        s1.info();
    }
}
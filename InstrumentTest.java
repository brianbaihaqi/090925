public class InstrumentTest {
    public static void main(String[] args) {
        Instrument piano = new Instrument("piano", 3000);
        Instrument kecapi = new Instrument("kecapi", 2000);

        piano.display();
        System.out.println();
        kecapi.display();
    }
    
}

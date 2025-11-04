import java.util.ArrayList;

public class Main {

   
    static class Bil {
        private String märke;
        private String modell;
        private String registreringsnummer;
        private int årsmodell;

        
        public Bil(String märke, String modell, String registreringsnummer, int årsmodell) {
            this.märke = märke;
            this.modell = modell;
            this.registreringsnummer = registreringsnummer;
            this.årsmodell = årsmodell;
        }

        
        public String getRegistreringsnummer() {
            return registreringsnummer;
        }

        
        public String toString() {
            return märke + " " + modell + " (" + registreringsnummer + ", " + årsmodell + ")";
        }
    }

    
    static class BilRegister {
      
        private ArrayList<Bil> bilar;

        
        public BilRegister() {
            bilar = new ArrayList<Bil>();
        }

       
        public Bil hittaBil(String registreringsnummer) {
            for (Bil bil : bilar) {
                if (bil.getRegistreringsnummer().equals(registreringsnummer)) {
                    return bil; 
                }
            }
            return null; 
        }

      
        public void läggTillBil(Bil bil) {
            if (hittaBil(bil.getRegistreringsnummer()) != null) {
                throw new IllegalArgumentException("Bilen med registreringsnummer " 
                    + bil.getRegistreringsnummer() + " finns redan i registret.");
            }
            bilar.add(bil);
        }

       
        public void taBortBil(String registreringsnummer) {
            Bil bil = hittaBil(registreringsnummer);
            if (bil == null) {
                throw new IllegalArgumentException("Bilen med registreringsnummer " 
                    + registreringsnummer + " finns inte i registret.");
            }
            bilar.remove(bil);
        }

        
        public String toString() {
            String text = "";
            for (Bil bil : bilar) {
                text += bil.toString() + "\n";
            }
            return text;
        }
    }

   
    public static void main(String[] args) {
        
        BilRegister register = new BilRegister();

        
        register.läggTillBil(new Bil("Volvo", "XC90", "ABC123", 2019));
        register.läggTillBil(new Bil("Saab", "9-5", "XYZ789", 2010));
        register.läggTillBil(new Bil("Tesla", "Model Y", "DEF456", 2023));

        
        System.out.println("Alla bilar i registret:");
        System.out.println(register.toString());

  
        register.taBortBil("XYZ789");
        System.out.println("\nEfter att ha tagit bort en bil:");
        System.out.println(register.toString());

        
        Bil bil = register.hittaBil("DEF456");
        System.out.println("\nHittad bil: " + bil);

        try {
            register.läggTillBil(new Bil("BMW", "M3", "ABC123", 1989));
        } catch (IllegalArgumentException e) {
            System.out.println("\nFel: " + e.getMessage());
        }
    }
}

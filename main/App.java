package main;
import java.util.Scanner;
import java.util.ArrayList;


public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Instrument> instruments = new ArrayList<>();
        boolean exit = false;

        while(!exit) {
            System.out.println("1) Lisää soitin");
            System.out.println("2) Listaa soittimet");
            System.out.println("3) Viritä kielisoittimet");
            System.out.println("4) Soita rumpuja");
            System.out.println("0) Lopeta ohjelma");

            if (sc.hasNext()) {
                int i = 0;
                i = Integer.parseInt(sc.nextLine());
                switch (i) {
                    case 1:
                        System.out.println("Minkä soittimen haluat lisätä? 1) Kitara, 2) Viulu, 3) Rummut");
                        int player = Integer.parseInt(sc.nextLine());

                        System.out.println("Anna valmistajan nimi:");
                        String manufacturer = sc.nextLine();

                        System.out.println("Anna hinta euroina:");
                        int price = Integer.parseInt(sc.nextLine());

                        if(player == 1){
                            Guitar guitar = new Guitar(manufacturer, price);
                            instruments.add(guitar);
                            System.out.println("Soitin lisätty listaan! ");

                        } else if (player == 2) {
                            Violin violin = new Violin(manufacturer, price);
                            instruments.add(violin);
                            System.out.println("Soitin lisätty listaan! ");

                        } else if (player == 3) {
                            Drum drum = new Drum(manufacturer, price);
                            instruments.add(drum);
                            System.out.println("Soitin lisätty listaan! ");

                        } else {
                            System.out.println("Virheellinen soitinvalinta.");
                        }
                        break;
                    
                    case 2:
                        if(instruments.isEmpty()) {
                            System.out.println("Ei lisättyjä soittimia.");
                            break;
                        } else {
                            for (Instrument instrument : instruments) {
                                System.out.println(instrument.getDetails());
                            }
                        }

                        break;

                    case 3:
                        for (Instrument instrument : instruments) {
                            if (instrument instanceof StringInstrument) {
                                StringInstrument si = (StringInstrument) instrument;
                                si.tune();
                            }
                            
                        }
                        


                        break;

                    case 4:
                        for (Instrument instrument : instruments) {
                            if(instrument instanceof Drum) {
                                Drum di = (Drum) instrument;
                                di.playBeat();
                            }
                            
                        }
                        break;
                    
                    case 0:
                        System.out.println("Kiitos ohjelman käytöstä.");
                        exit = true;
                        break;
                
                    default:
                        System.out.println("Syöte oli väärä");
                        break;
                }
            }
        }
    sc.close(); 
    }
    
}

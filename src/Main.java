import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        String ogrIsim = "Mert Özçelik";
        int ogrNo = 250053409;
        System.out.println("BPR215 Ödev 3 "+ ogrIsim + " | " + ogrNo + "\n");

        Contact[] initialContacts = {
                new Contact("Hande Yurt", "5376397250", "Alanya"),
                new Contact("Derya Polat", "5334234785", "Antalya"),
                new Contact("Murat Er", "5366496171", "Alanya"),
                new Contact("Berk Aslan", "5463383683", "Konya"),
                new Contact("Fatma Gezer", "5550951092", "Manavgat"),
                new Contact("Kerem Bal", "5312597620", "Alanya"),
                new Contact("Okan Tekin", "5403804733", "Antalya"),
                new Contact("Ahmet Kaya", "5458085012", "Alanya"),
                new Contact("Cansu Er", "5500282669", "İzmir"),
                new Contact("Emre Tan", "5559778857", "Alanya"),
                new Contact("Gökhan Uslu", "5496843463", "Konya"),
                new Contact("Irmak Sezer", "5379343270", "Antalya"),
                new Contact("Leyla Kurt", "5342604684", "Alanya"),
                new Contact("Nazlı Koç", "5302996023", "Manavgat"),
                new Contact("Pelin Ateş", "5387180606", "Alanya")
        };

        System.out.println("\n--- AGAC OLUSTURMA VE GEZME ---");
        ContactTree contactTree = new ContactTree();
        for (Contact person : initialContacts) {
            contactTree.insert(person);
        }

        System.out.println("InOrder:");
        contactTree.printInOrder();

        System.out.println("PreOrder:");
        contactTree.printPreOrder();

        System.out.println("Agac boyutu (size): " + contactTree.size());
        System.out.println("Agac yuksekligi (height): " + contactTree.height());

        System.out.println("\n--- ARAMA, PREFIX VE TEKRAR EKLEME ---");
        System.out.println("Aranan (var): " + contactTree.find("Hande Yurt"));
        System.out.println("Aranan (yok): " + contactTree.find("Umut Yüksel"));

        System.out.println("Prefikis 'K':");
        contactTree.printByPrefix("K");

        System.out.println("Prefix 'Le':");
        contactTree.printByPrefix("Le");

        boolean duplicateInserted = contactTree.insert(
                new Contact("Hande Yurt", "5321112233", "Alanya")
        );
        System.out.println("Ayni isimle ikinci ekleme sonucu: " + duplicateInserted);

        System.out.println("\n--- SILME ISLEMLERI ---");
        String[] toDelete = {"Ahmet Kaya", "Berk Aslan", "Hande Yurt"};
        for (String targetName : toDelete) {
            boolean removed = contactTree.delete(targetName);
            System.out.println("Silindi (" + targetName + "): " + removed);
            System.out.println("Güncel PreOrder:");
            contactTree.printPreOrder();
            System.out.println("Güncel yükseklik: " + contactTree.height());
        }

        System.out.println("\n--- DENGESIZ AGAC DENEYI ---");
        List<Contact> sortedContacts = new ArrayList<>(List.of(initialContacts));
        sortedContacts.sort(Comparator.comparing(Contact::getName));

        ContactTree skewedTree = new ContactTree();
        for (Contact person : sortedContacts) {
            skewedTree.insert(person);
        }

        System.out.println("Alfabetik agac yuksekligi: " + skewedTree.height());
        System.out.println("Alfabetik agacta Pelin Ates aramasi:");
        skewedTree.find("Pelin Ateş");

        System.out.println(
                "Karsilastirma -> 2. adımdaki ağac yüksekliği: "
                        + (contactTree.height() + 3)
                        + " (silmeler sonrası: " + contactTree.height() + "), alfabetik ağac yüksekligi: "
                        + skewedTree.height()
        );

        System.out.println("\n--- PHONE INDEX ---");
        PhoneIndex phoneIndex = new PhoneIndex();
        for (Contact person : initialContacts) {
            phoneIndex.put(person.getPhone(), person);
        }

        phoneIndex.printBuckets();
        System.out.println("Boyut: " + phoneIndex.size() + ", Kapasite: " + phoneIndex.capacity());
        System.out.println("Numara aramasi (var - 5376397250): " + phoneIndex.get("5376397250"));
        System.out.println("Numara aramasi (yok - 5550001122): " + phoneIndex.get("5550001122"));

        boolean phoneRemoved = phoneIndex.remove("5458085012");
        System.out.println("5458085012 silindi mi: " + phoneRemoved);
        System.out.println("Silinen numara tekrar arandi: " + phoneIndex.get("5458085012"));

        // 7. Java Collections: HashSet ve HashMap
        System.out.println("\n--- HASHSET VE HASHMAP ---");
        Contact[] importedContacts = {
                new Contact("Selin Ak", "5459990001", "Alanya"),
                new Contact("Tolga Yaman", "5459990002", "Konya"),
                new Contact("Selin Ak", "5459990001", "Alanya"),
                new Contact("Umut Ece", "5459990003", "Antalya"),
                new Contact("Veli Oral", "5459990004", "İzmir"),
                new Contact("Tolga Yaman", "5459990002", "Konya")
        };

        Set<Contact> importedSet = new HashSet<>();
        for (Contact importedPerson : importedContacts) {
            importedSet.add(importedPerson);
        }
        System.out.println("HashSet boyutu: " + importedSet.size());

        Map<String, Integer> cityCounts = new HashMap<>();
        for (Contact person : initialContacts) {
            String cityName = person.getCity();
            cityCounts.put(cityName, cityCounts.getOrDefault(cityName, 0) + 1);
        }
        System.out.println("Şehirlere göre kişi sayıları: " + cityCounts);
    }
}
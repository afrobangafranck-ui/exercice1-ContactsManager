public class Main {

    // Classe Contact (incluse dans le même fichier)
    static class Contact {
        String name;
        String phoneNumber;
    }

    Contact[] myFriends;
    int friendsCount;

    // Constructeur
    public Main() {
        myFriends = new Contact[100];
        friendsCount = 0;
    }

    // Ajouter un contact
    public void addContact(Contact contact) {
        myFriends[friendsCount] = contact;
        friendsCount++;
    }

    // Rechercher un contact
    public Contact searchContact(String name) {
        for (int i = 0; i < friendsCount; i++) {
            if (myFriends[i].name.equals(name)) {
                return myFriends[i];
            }
        }
        return null;
    }

    // Méthode principale
    public static void main(String[] args) {

        Main myContactsManager = new Main();

        // Contact 1
        Contact c1 = new Contact();
        c1.name = "Paul";
        c1.phoneNumber = "01020304";
        myContactsManager.addContact(c1);

        // Contact 2
        Contact c2 = new Contact();
        c2.name = "Alice";
        c2.phoneNumber = "05060708";
        myContactsManager.addContact(c2);

        // Contact 3
        Contact c3 = new Contact();
        c3.name = "Jean";
        c3.phoneNumber = "07080910";
        myContactsManager.addContact(c3);

        // Contact 4
        Contact c4 = new Contact();
        c4.name = "Marie";
        c4.phoneNumber = "11121314";
        myContactsManager.addContact(c4);

        // Contact 5
        Contact c5 = new Contact();
        c5.name = "Koffi";
        c5.phoneNumber = "15161718";
        myContactsManager.addContact(c5);

        // Recherche
        Contact result = myContactsManager.searchContact("Alice");

        if (result != null) {
            System.out.println("Numéro : " + result.phoneNumber);
        } else {
            System.out.println("Contact non trouvé");
        }
    }
}
